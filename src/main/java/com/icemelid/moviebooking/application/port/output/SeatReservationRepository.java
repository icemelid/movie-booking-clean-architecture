
package com.icemelid.moviebooking.application.port.output;

import com.icemelid.moviebooking.domain.model.SeatReservation;

import java.util.Optional;
import java.util.UUID;

public interface SeatReservationRepository {

    SeatReservation save(SeatReservation reservation);

    Optional<SeatReservation> findById(UUID reservationId);

    boolean existsActiveReservation(
            UUID screeningId,
            UUID seatId
    );
}

