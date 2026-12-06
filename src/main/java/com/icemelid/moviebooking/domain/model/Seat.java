
package com.icemelid.moviebooking.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Seat {

    private final UUID id;
    private final UUID roomId;
    private final String row;
    private final int number;

    public Seat(UUID id, UUID roomId, String row, int number) {
        this.id = Objects.requireNonNull(id, "Seat ID cannot be null");
        this.roomId = Objects.requireNonNull(roomId, "Room ID cannot be null");

        if (row == null || row.isBlank()) {
            throw new IllegalArgumentException("Row cannot be empty");
        }

        if (number <= 0) {
            throw new IllegalArgumentException("Seat number must be positive");
        }

        this.row = row;
        this.number = number;
    }

    public UUID getId() {
        return id;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public String getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Seat other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

