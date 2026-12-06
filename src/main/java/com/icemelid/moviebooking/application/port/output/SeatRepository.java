
package com.icemelid.moviebooking.application.port.output;

import com.icemelid.moviebooking.domain.model.Seat;

import java.util.Optional;
import java.util.UUID;

public interface SeatRepository {

    Optional<Seat> findById(UUID seatId);
}

