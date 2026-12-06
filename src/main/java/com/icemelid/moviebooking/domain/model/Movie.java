
package com.icemelid.moviebooking.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class Movie {

    private final UUID id;
    private final String title;
    private final int durationMinutes;
    private boolean active;

    public Movie(UUID id, String title, int durationMinutes) {
        this.id = Objects.requireNonNull(id, "Movie ID cannot be null");

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Movie title cannot be empty");
        }

        if (durationMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Movie duration must be greater than zero"
            );
        }

        this.title = title;
        this.durationMinutes = durationMinutes;
        this.active = true;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Movie other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

