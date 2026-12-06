
package com.icemelid.moviebooking.domain.model;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SeatTest {

    @Test
    void shouldCreateSeatWithValidData() {
        UUID id = UUID.randomUUID();
        UUID roomId = UUID.randomUUID();

        Seat seat = new Seat(id, roomId, "A", 1);

        assertEquals(id, seat.getId());
        assertEquals(roomId, seat.getRoomId());
        assertEquals("A", seat.getRow());
        assertEquals(1, seat.getNumber());
    }

    @Test
    void shouldRejectNullId() {
        UUID roomId = UUID.randomUUID();

        assertThrows(NullPointerException.class,
                () -> new Seat(null, roomId, "A", 1));
    }

    @Test
    void shouldRejectNullRoomId() {
        assertThrows(NullPointerException.class,
                () -> new Seat(UUID.randomUUID(), null, "A", 1));
    }

    @Test
    void shouldRejectNullRow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Seat(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        null,
                        1
                ));
    }

    @Test
    void shouldRejectBlankRow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Seat(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        "   ",
                        1
                ));
    }

    @Test
    void shouldRejectZeroOrNegativeSeatNumber() {
        UUID roomId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class,
                () -> new Seat(UUID.randomUUID(), roomId, "A", 0));

        assertThrows(IllegalArgumentException.class,
                () -> new Seat(UUID.randomUUID(), roomId, "A", -1));
    }

    @Test
    void shouldConsiderSeatsWithSameIdAsEqual() {
        UUID id = UUID.randomUUID();
        UUID roomId = UUID.randomUUID();

        Seat seat1 = new Seat(id, roomId, "A", 1);
        Seat seat2 = new Seat(id, roomId, "B", 5);

        assertEquals(seat1, seat2);
        assertEquals(seat1.hashCode(), seat2.hashCode());
    }

    @Test
    void shouldConsiderSeatsWithDifferentIdsAsDifferent() {
        UUID roomId = UUID.randomUUID();

        Seat seat1 = new Seat(
                UUID.randomUUID(), roomId, "A", 1);

        Seat seat2 = new Seat(
                UUID.randomUUID(), roomId, "A", 1);

        assertNotEquals(seat1, seat2);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Seat seat = new Seat(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "A",
                1
        );

        assertNotEquals(null, seat);
        assertNotEquals("A", seat);
    }
}

