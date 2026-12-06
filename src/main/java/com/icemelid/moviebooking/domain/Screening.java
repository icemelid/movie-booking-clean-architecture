
package com.icemelid.moviebooking.domain;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.icemelid.moviebooking.domain.model.Movie;

public class Screening {

    private final UUID id;
    private final Movie movie;
    private final LocalDateTime startTime;
    private final UUID roomId;

    public Screening(
            UUID id,
            Movie movie2,
            LocalDateTime startTime,
            UUID roomId) {

        this.id = Objects.requireNonNull(
                id, "Screening ID cannot be null");

        this.movie = Objects.requireNonNull(
                movie2, "Movie cannot be null");

        this.startTime = Objects.requireNonNull(
                startTime, "Start time cannot be null");

        this.roomId = Objects.requireNonNull(
                roomId, "Room ID cannot be null");

        if (!movie2.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot schedule an inactive movie");
        }
    }

    public UUID getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public UUID getRoomId() {
        return roomId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Screening other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
