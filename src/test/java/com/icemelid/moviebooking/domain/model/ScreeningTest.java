
package com.icemelid.moviebooking.domain.model;

import org.junit.jupiter.api.Test;

import com.icemelid.moviebooking.domain.model.Movie;
import com.icemelid.moviebooking.domain.Screening;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ScreeningTest {

    @Test
    void shouldCreateScreeningWithValidData() {

        // Arrange
        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        UUID screeningId = UUID.randomUUID();
        UUID roomId = UUID.randomUUID();

        LocalDateTime startTime =
                LocalDateTime.of(2026, 12, 10, 18, 30);

        // Act
        Screening screening = new Screening(
                screeningId,
                movie,
                startTime,
                roomId
        );

        // Act UUID id, UUID roomId, String row, int number
        Seat seat = new Seat(
                screeningId,
                roomId,
                "3",
                4
        );

        // Assert
        assertEquals(screeningId, screening.getId());
        assertEquals(movie, screening.getMovie());
        assertEquals(startTime, screening.getStartTime());

        // assertEquals("Room 1", screening.getRoomId());

        if (!screening.getRoomId().equals(seat.getRoomId())) {
            throw new IllegalArgumentException(
                    "Seat does not belong to the screening room");
        }
    }

    @Test
    void shouldRejectNullMovie() {

        assertThrows(NullPointerException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        null,
                        LocalDateTime.now(),
                        UUID.randomUUID()
                ));
    }

    @Test
    void shouldRejectInactiveMovie() {

        // Arrange
        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        movie.deactivate();

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        movie,
                        LocalDateTime.now(),
                        UUID.randomUUID()
                ));
    }

    @Test
    void shouldRejectNullStartTime() {

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        assertThrows(NullPointerException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        movie,
                        null,
                        UUID.randomUUID()
                ));
    }

    @Test
    void shouldRejectNullRoomId() {

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        assertThrows(NullPointerException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        movie,
                        LocalDateTime.now(),
                        null
                ));
    }

    @Test
    void shouldConsiderScreeningsWithSameIdAsEqual() {

        // Arrange
        UUID screeningId = UUID.randomUUID();
        UUID roomId = UUID.randomUUID();

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        LocalDateTime startTime =
                LocalDateTime.of(2026, 12, 10, 18, 30);

        Screening screening1 = new Screening(
                screeningId, movie, startTime, roomId
        );

        Screening screening2 = new Screening(
                screeningId, movie, startTime.plusHours(2), roomId
        );

        // Assert
        assertEquals(screening1, screening2);
        assertEquals(screening1.hashCode(), screening2.hashCode());
    }
}
