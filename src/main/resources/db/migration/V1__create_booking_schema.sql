
-- ============================================================
-- V1: Initial cinema booking schema
-- ============================================================

-- 1. MOVIE
CREATE TABLE movie (
    id UUID PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    duration_minutes INTEGER NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT chk_movie_duration
        CHECK (duration_minutes > 0),

    CONSTRAINT chk_movie_title
        CHECK (LENGTH(TRIM(title)) > 0)
);

-- 2. ROOM
CREATE TABLE room (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    capacity INTEGER NOT NULL,

    CONSTRAINT chk_room_capacity
        CHECK (capacity > 0),

    CONSTRAINT chk_room_name
        CHECK (LENGTH(TRIM(name)) > 0)
);

-- 3. SEAT
CREATE TABLE seat (
    id UUID PRIMARY KEY,
    room_id UUID NOT NULL,
    row_label VARCHAR(10) NOT NULL,
    seat_number INTEGER NOT NULL,

    CONSTRAINT fk_seat_room
        FOREIGN KEY (room_id)
        REFERENCES room (id),

    CONSTRAINT uk_seat_position
        UNIQUE (room_id, row_label, seat_number),

    CONSTRAINT uk_seat_id_room
        UNIQUE (id, room_id),

    CONSTRAINT chk_seat_number
        CHECK (seat_number > 0),

    CONSTRAINT chk_seat_row
        CHECK (LENGTH(TRIM(row_label)) > 0)
);

-- 4. SCREENING
CREATE TABLE screening (
    id UUID PRIMARY KEY,
    movie_id UUID NOT NULL,
    room_id UUID NOT NULL,
    start_time TIMESTAMPTZ NOT NULL,

    CONSTRAINT fk_screening_movie
        FOREIGN KEY (movie_id)
        REFERENCES movie (id),

    CONSTRAINT fk_screening_room
        FOREIGN KEY (room_id)
        REFERENCES room (id),

    CONSTRAINT uk_screening_id_room
        UNIQUE (id, room_id)
);

CREATE INDEX idx_screening_start_time
    ON screening (start_time);

-- 5. SEAT RESERVATION
CREATE TABLE seat_reservation (
    id UUID PRIMARY KEY,
    screening_id UUID NOT NULL,
    seat_id UUID NOT NULL,
    room_id UUID NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    expires_at TIMESTAMPTZ NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_reservation_screening_room
        FOREIGN KEY (screening_id, room_id)
        REFERENCES screening (id, room_id),

    CONSTRAINT fk_reservation_seat_room
        FOREIGN KEY (seat_id, room_id)
        REFERENCES seat (id, room_id),

    CONSTRAINT chk_reservation_status
        CHECK (status IN (
            'PENDING',
            'CONFIRMED',
            'CANCELLED',
            'EXPIRED'
        )),

    CONSTRAINT chk_reservation_expiration
        CHECK (expires_at > created_at)
);

-- A seat cannot have two active reservations
-- for the same screening.
CREATE UNIQUE INDEX uk_active_seat_reservation
    ON seat_reservation (screening_id, seat_id)
    WHERE status IN ('PENDING', 'CONFIRMED');

-- Helps identify pending reservations that need expiration.
CREATE INDEX idx_pending_reservation_expiration
    ON seat_reservation (expires_at)
    WHERE status = 'PENDING';
