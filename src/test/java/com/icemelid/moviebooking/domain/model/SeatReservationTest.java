
package com.icemelid.moviebooking.domain.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SeatReservationTest {

    private UUID reservationId;
    private UUID screeningId;
    private UUID seatId;
    private Instant createdAt;
    private SeatReservation reservation;

    @BeforeEach
    void setUp() {
        reservationId = UUID.randomUUID();
        screeningId = UUID.randomUUID();
        seatId = UUID.randomUUID();

        createdAt = Instant.parse("2026-12-06T10:00:00Z");

        reservation = new SeatReservation(
                reservationId,
                screeningId,
                seatId,
                createdAt
        );
    }

    @Test
    void shouldCreateReservationWithPendingStatus() {
        assertEquals(reservationId, reservation.getId());
        assertEquals(screeningId, reservation.getScreeningId());
        assertEquals(seatId, reservation.getSeatId());
        assertEquals(createdAt, reservation.getCreatedAt());
        assertEquals(ReservationStatus.PENDING, reservation.getStatus());
    }

    @Test
    void shouldRejectNullReservationId() {
        assertThrows(NullPointerException.class,
                () -> new SeatReservation(
                        null, screeningId, seatId, createdAt));
    }

    @Test
    void shouldRejectNullScreeningId() {
        assertThrows(NullPointerException.class,
                () -> new SeatReservation(
                        reservationId, null, seatId, createdAt));
    }

    @Test
    void shouldRejectNullSeatId() {
        assertThrows(NullPointerException.class,
                () -> new SeatReservation(
                        reservationId, screeningId, null, createdAt));
    }

    @Test
    void shouldRejectNullCreationTime() {
        assertThrows(NullPointerException.class,
                () -> new SeatReservation(
                        reservationId, screeningId, seatId, null));
    }

    @Test
    void shouldSetExpirationTimeToTenMinutesAfterCreation() {
        Instant expectedExpiration = createdAt.plusSeconds(600);

        assertEquals(expectedExpiration, reservation.getExpiresAt());
    }

    @Test
    void shouldNotBeExpiredBeforeExpirationTime() {
        Instant currentTime = createdAt.plusSeconds(599);

        assertFalse(reservation.isExpired(currentTime));
    }

    @Test
    void shouldBeExpiredAtExpirationTime() {
        Instant currentTime = createdAt.plusSeconds(600);

        assertTrue(reservation.isExpired(currentTime));
    }

    @Test
    void shouldRejectNullCurrentTimeWhenCheckingExpiration() {
        assertThrows(NullPointerException.class,
                () -> reservation.isExpired(null));
    }

    @Test
    void shouldConfirmReservationBeforeExpiration() {
        Instant confirmationTime = createdAt.plusSeconds(300);

        reservation.confirm(confirmationTime);

        assertEquals(ReservationStatus.CONFIRMED, reservation.getStatus());
    }

    @Test
    void shouldExpireReservationWhenConfirmationIsTooLate() {
        Instant confirmationTime = createdAt.plusSeconds(600);

        assertThrows(IllegalStateException.class,
                () -> reservation.confirm(confirmationTime));

        assertEquals(ReservationStatus.EXPIRED, reservation.getStatus());
    }

    @Test
    void shouldCancelPendingReservation() {
        reservation.cancel();

        assertEquals(ReservationStatus.CANCELLED, reservation.getStatus());
    }

    @Test
    void shouldRejectCancellationOfConfirmedReservation() {
        reservation.confirm(createdAt.plusSeconds(300));

        assertThrows(IllegalStateException.class,
                () -> reservation.cancel());

        assertEquals(ReservationStatus.CONFIRMED, reservation.getStatus());
    }

    @Test
    void shouldRejectConfirmationOfCancelledReservation() {
        reservation.cancel();

        assertThrows(IllegalStateException.class,
                () -> reservation.confirm(createdAt.plusSeconds(100)));
    }

    @Test
    void shouldExpirePendingReservationAfterExpirationTime() {
        Instant expirationTime = createdAt.plusSeconds(600);

        reservation.expire(expirationTime);

        assertEquals(ReservationStatus.EXPIRED, reservation.getStatus());
    }

    @Test
    void shouldRejectExpirationBeforeExpirationTime() {
        Instant currentTime = createdAt.plusSeconds(599);

        assertThrows(IllegalStateException.class,
                () -> reservation.expire(currentTime));

        assertEquals(ReservationStatus.PENDING, reservation.getStatus());
    }

    @Test
    void shouldRejectExpirationOfConfirmedReservation() {
        reservation.confirm(createdAt.plusSeconds(300));

        assertThrows(IllegalStateException.class,
                () -> reservation.expire(createdAt.plusSeconds(600)));

        assertEquals(ReservationStatus.CONFIRMED, reservation.getStatus());
    }

    @Test
    void shouldRejectNullCurrentTimeWhenConfirming() {
        assertThrows(NullPointerException.class,
                () -> reservation.confirm(null));
    }

    @Test
    void shouldRejectNullCurrentTimeWhenExpiring() {
        assertThrows(NullPointerException.class,
                () -> reservation.expire(null));
    }
}

