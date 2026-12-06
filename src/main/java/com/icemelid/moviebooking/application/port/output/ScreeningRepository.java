package com.icemelid.moviebooking.application.port.output;

import com.icemelid.moviebooking.domain.Screening;

import java.util.Optional;
import java.util.UUID;

public interface ScreeningRepository {

    Optional<Screening> findById(UUID screeningId);
}

