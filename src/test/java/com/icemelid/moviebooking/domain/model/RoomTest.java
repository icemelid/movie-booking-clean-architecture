
package com.icemelid.moviebooking.domain.model;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void shouldCreateRoomWithValidData() {
        UUID id = UUID.randomUUID();

        Room room = new Room(id, "Room 1", 120);

        assertEquals(id, room.getId());
        assertEquals("Room 1", room.getName());
        assertEquals(120, room.getCapacity());
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(NullPointerException.class,
                () -> new Room(null, "Room 1", 120));
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(UUID.randomUUID(), null, 120));
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(UUID.randomUUID(), "   ", 120));
    }

    @Test
    void shouldRejectZeroCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(UUID.randomUUID(), "Room 1", 0));
    }

    @Test
    void shouldRejectNegativeCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(UUID.randomUUID(), "Room 1", -10));
    }

    @Test
    void shouldConsiderRoomsWithSameIdAsEqual() {
        UUID id = UUID.randomUUID();

        Room room1 = new Room(id, "Room 1", 120);
        Room room2 = new Room(id, "Room 2", 200);

        assertEquals(room1, room2);
        assertEquals(room1.hashCode(), room2.hashCode());
    }

    @Test
    void shouldConsiderRoomsWithDifferentIdsAsDifferent() {
        Room room1 = new Room(UUID.randomUUID(), "Room 1", 120);
        Room room2 = new Room(UUID.randomUUID(), "Room 1", 120);

        assertNotEquals(room1, room2);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Room room = new Room(UUID.randomUUID(), "Room 1", 120);

        assertNotEquals(null, room);
        assertNotEquals("Room 1", room);
    }
}

