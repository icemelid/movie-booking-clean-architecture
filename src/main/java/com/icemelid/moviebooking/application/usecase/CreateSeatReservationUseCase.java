
package com.icemelid.moviebooking.application.usecase;

import com.icemelid.moviebooking.application.port.output.ScreeningRepository;
import com.icemelid.moviebooking.application.port.output.SeatRepository;
import com.icemelid.moviebooking.application.port.output.SeatReservationRepository;
import com.icemelid.moviebooking.domain.Screening;
import com.icemelid.moviebooking.domain.model.Seat;
import com.icemelid.moviebooking.domain.model.SeatReservation;

import java.time.Instant;
import java.util.UUID;

public class CreateSeatReservationUseCase {

    private final ScreeningRepository screeningRepository;
    private final SeatRepository seatRepository;
    private final SeatReservationRepository reservationRepository;

    public CreateSeatReservationUseCase(
            ScreeningRepository screeningRepository,
            SeatRepository seatRepository,
            SeatReservationRepository reservationRepository) {

        this.screeningRepository = screeningRepository;
        this.seatRepository = seatRepository;
        this.reservationRepository = reservationRepository;
    }

    public SeatReservation execute(
            UUID screeningId,
            UUID seatId,
            Instant currentTime) {

        Screening screening = screeningRepository.findById(screeningId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Screening not found"));

        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Seat not found"));

        if (!screening.getRoomId().equals(seat.getRoomId())) {
            throw new IllegalArgumentException(
                    "Seat does not belong to the screening room");
        }

        if (reservationRepository.existsActiveReservation(
                screeningId, seatId)) {
            throw new IllegalStateException(
                    "Seat already has an active reservation");
        }

        SeatReservation reservation = new SeatReservation(
                UUID.randomUUID(),
                screeningId,
                seatId,
                currentTime
        );

        return reservationRepository.save(reservation);
    }
}

