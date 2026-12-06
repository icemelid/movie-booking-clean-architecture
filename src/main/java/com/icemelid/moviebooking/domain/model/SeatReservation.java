
package com.icemelid.moviebooking.domain.model;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class SeatReservation {

    private static final Duration RESERVATION_DURATION =
            Duration.ofMinutes(10);

    private final UUID id;
    private final UUID screeningId;
    private final UUID seatId;
    private final Instant createdAt;
    private final Instant expiresAt;

    private ReservationStatus status;

    public SeatReservation(
            UUID id,
            UUID screeningId,
            UUID seatId,
            Instant createdAt) {

        this.id = Objects.requireNonNull(id, "Reservation ID cannot be null");
        this.screeningId = Objects.requireNonNull(
                screeningId, "Screening ID cannot be null");
        this.seatId = Objects.requireNonNull(
                seatId, "Seat ID cannot be null");
        this.createdAt = Objects.requireNonNull(
                createdAt, "Creation time cannot be null");

        this.expiresAt = createdAt.plus(RESERVATION_DURATION);
        this.status = ReservationStatus.PENDING;
    }

    public UUID getId() {
        return id;
    }

    public UUID getScreeningId() {
        return screeningId;
    }

    public UUID getSeatId() {
        return seatId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public boolean isExpired(Instant currentTime) {
        Objects.requireNonNull(currentTime, "Current time cannot be null");

        return status == ReservationStatus.PENDING
                && !currentTime.isBefore(expiresAt);
    }

    public void confirm(Instant currentTime) {
        Objects.requireNonNull(currentTime, "Current time cannot be null");

        if (status != ReservationStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending reservations can be confirmed");
        }

        if (isExpired(currentTime)) {
            status = ReservationStatus.EXPIRED;
            throw new IllegalStateException(
                    "Reservation has expired");
        }

        status = ReservationStatus.CONFIRMED;
    }

    public void cancel() {
        if (status != ReservationStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending reservations can be cancelled");
        }

        status = ReservationStatus.CANCELLED;
    }

    public void expire(Instant currentTime) {
        Objects.requireNonNull(currentTime, "Current time cannot be null");

        if (status != ReservationStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending reservations can expire");
        }

        if (!isExpired(currentTime)) {
            throw new IllegalStateException(
                    "Reservation has not expired yet");
        }

        status = ReservationStatus.EXPIRED;
    }
}

