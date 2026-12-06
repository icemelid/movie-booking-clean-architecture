
package com.icemelid.moviebooking.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Room {

    private final UUID id;
    private final String name;
    private final int capacity;

    public Room(UUID id, String name, int capacity) {
        this.id = Objects.requireNonNull(id, "Room ID cannot be null");

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Room name cannot be empty");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Room capacity must be positive");
        }

        this.name = name;
        this.capacity = capacity;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Room other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
