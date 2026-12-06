
package com.icemelid.moviebooking.domain;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Screening {

    private final UUID id;
    private final Movie movie;
    private final LocalDateTime startTime;
    private final String room;

    public Screening(
            UUID id,
            Movie movie,
            LocalDateTime startTime,
            String room) {

        this.id = Objects.requireNonNull(id, "Screening ID cannot be null");
        this.movie = Objects.requireNonNull(movie, "Movie cannot be null");
        this.startTime = Objects.requireNonNull(startTime, "Start time cannot be null");

        if (!movie.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot schedule an inactive movie");
        }

        if (room == null || room.isBlank()) {
            throw new IllegalArgumentException("Room cannot be empty");
        }

        this.room = room;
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

    public String getRoom() {
        return room;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Screening other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
