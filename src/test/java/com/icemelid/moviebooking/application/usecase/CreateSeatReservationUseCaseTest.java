
package com.icemelid.moviebooking.application.usecase;

import com.icemelid.moviebooking.application.port.output.ScreeningRepository;
import com.icemelid.moviebooking.application.port.output.SeatRepository;
import com.icemelid.moviebooking.application.port.output.SeatReservationRepository;
import com.icemelid.moviebooking.domain.model.Movie;
import com.icemelid.moviebooking.domain.Screening;
import com.icemelid.moviebooking.domain.model.Seat;
import com.icemelid.moviebooking.domain.model.SeatReservation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateSeatReservationUseCaseTest {

    @Mock
    private ScreeningRepository screeningRepository;

    @Mock
    private SeatRepository seatRepository;

    @Mock
    private SeatReservationRepository reservationRepository;

    @InjectMocks
    private CreateSeatReservationUseCase useCase;

    private UUID screeningId;
    private UUID seatId;
    private UUID roomId;
    private Instant currentTime;

    private Screening screening;
    private Seat seat;

    @BeforeEach
    void setUp() {
        screeningId = UUID.randomUUID();
        seatId = UUID.randomUUID();
        roomId = UUID.randomUUID();

        currentTime = Instant.parse("2026-12-06T10:00:00Z");

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        screening = new Screening(
                screeningId,
                movie,
                LocalDateTime.parse("2026-12-07T18:00:00"),
                roomId
        );

        seat = new Seat(
                seatId,
                roomId,
                "A",
                1
        );
    }

    @Test
    void shouldCreateSeatReservationSuccessfully() {
        when(screeningRepository.findById(screeningId))
                .thenReturn(Optional.of(screening));

        when(seatRepository.findById(seatId))
                .thenReturn(Optional.of(seat));

        when(reservationRepository.existsActiveReservation(
                screeningId, seatId))
                .thenReturn(false);

        when(reservationRepository.save(any(SeatReservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        SeatReservation result = useCase.execute(
                screeningId,
                seatId,
                currentTime
        );

        assertNotNull(result);
        assertEquals(screeningId, result.getScreeningId());
        assertEquals(seatId, result.getSeatId());
        assertEquals(currentTime, result.getCreatedAt());
        assertEquals(
                currentTime.plusSeconds(600),
                result.getExpiresAt()
        );
        assertEquals(
                com.icemelid.moviebooking.domain.model.ReservationStatus.PENDING,
                result.getStatus()
        );

        verify(reservationRepository).save(any(SeatReservation.class));
    }

    @Test
    void shouldThrowExceptionWhenScreeningDoesNotExist() {
        when(screeningRepository.findById(screeningId))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(screeningId, seatId, currentTime));

        verifyNoInteractions(seatRepository, reservationRepository);
    }

    @Test
    void shouldThrowExceptionWhenSeatDoesNotExist() {
        when(screeningRepository.findById(screeningId))
                .thenReturn(Optional.of(screening));

        when(seatRepository.findById(seatId))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(screeningId, seatId, currentTime));

        verifyNoInteractions(reservationRepository);
    }

    @Test
    void shouldRejectSeatFromDifferentRoom() {
        when(screeningRepository.findById(screeningId))
                .thenReturn(Optional.of(screening));

        Seat seatFromAnotherRoom = new Seat(
                seatId,
                UUID.randomUUID(),
                "A",
                1
        );

        when(seatRepository.findById(seatId))
                .thenReturn(Optional.of(seatFromAnotherRoom));

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(screeningId, seatId, currentTime));

        verify(reservationRepository, never())
                .save(any(SeatReservation.class));
        verify(reservationRepository, never())
                .existsActiveReservation(any(), any());
    }

    @Test
    void shouldRejectSeatWithExistingActiveReservation() {
        when(screeningRepository.findById(screeningId))
                .thenReturn(Optional.of(screening));

        when(seatRepository.findById(seatId))
                .thenReturn(Optional.of(seat));

        when(reservationRepository.existsActiveReservation(
                screeningId, seatId))
                .thenReturn(true);

        assertThrows(IllegalStateException.class,
                () -> useCase.execute(screeningId, seatId, currentTime));

        verify(reservationRepository, never())
                .save(any(SeatReservation.class));
    }

    @Test
    void shouldNotSaveReservationWhenCurrentTimeIsNull() {
        when(screeningRepository.findById(screeningId))
                .thenReturn(Optional.of(screening));

        when(seatRepository.findById(seatId))
                .thenReturn(Optional.of(seat));

        when(reservationRepository.existsActiveReservation(
                screeningId, seatId))
                .thenReturn(false);

        assertThrows(NullPointerException.class,
                () -> useCase.execute(screeningId, seatId, null));

        verify(reservationRepository, never())
                .save(any(SeatReservation.class));
    }
}

