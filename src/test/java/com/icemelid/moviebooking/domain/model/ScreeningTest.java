
package com.icemelid.moviebooking.domain.model;

import org.junit.jupiter.api.Test;

import com.icemelid.moviebooking.domain.Movie;
import com.icemelid.moviebooking.domain.Screening;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ScreeningTest {

    @Test
    void shouldCreateScreeningWithValidData() {

        // Arrange
        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        UUID screeningId = UUID.randomUUID();

        LocalDateTime startTime =
                LocalDateTime.of(2026, 12, 10, 18, 30);

        // Act
        Screening screening = new Screening(
                screeningId,
                movie,
                startTime,
                "Room 1"
        );

        // Assert
        assertEquals(screeningId, screening.getId());
        assertEquals(movie, screening.getMovie());
        assertEquals(startTime, screening.getStartTime());
        assertEquals("Room 1", screening.getRoom());
    }

    @Test
    void shouldRejectNullMovie() {

        assertThrows(NullPointerException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        null,
                        LocalDateTime.now(),
                        "Room 1"
                ));
    }

    @Test
    void shouldRejectInactiveMovie() {

        // Arrange
        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        movie.deactivate();

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        movie,
                        LocalDateTime.now(),
                        "Room 1"
                ));
    }

    @Test
    void shouldRejectNullStartTime() {

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        assertThrows(NullPointerException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        movie,
                        null,
                        "Room 1"
                ));
    }

    @Test
    void shouldRejectBlankRoom() {

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        assertThrows(IllegalArgumentException.class,
                () -> new Screening(
                        UUID.randomUUID(),
                        movie,
                        LocalDateTime.now(),
                        "   "
                ));
    }

    @Test
    void shouldConsiderScreeningsWithSameIdAsEqual() {

        // Arrange
        UUID screeningId = UUID.randomUUID();

        Movie movie = new Movie(
                UUID.randomUUID(),
                "Interstellar",
                169
        );

        LocalDateTime startTime =
                LocalDateTime.of(2026, 12, 10, 18, 30);

        Screening screening1 = new Screening(
                screeningId, movie, startTime, "Room 1"
        );

        Screening screening2 = new Screening(
                screeningId, movie, startTime.plusHours(2), "Room 2"
        );

        // Assert
        assertEquals(screening1, screening2);
        assertEquals(screening1.hashCode(), screening2.hashCode());
    }
}
