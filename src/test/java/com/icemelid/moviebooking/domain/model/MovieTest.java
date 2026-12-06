package com.icemelid.moviebooking.domain.model;

import org.junit.jupiter.api.Test;

import com.icemelid.moviebooking.domain.model.Movie;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class MovieTest {

    @Test
    void shouldCreateMovieWithValidData() {

        // Arrange: preparar los datos
        UUID id = UUID.randomUUID();

        // Act: ejecutar la operación
        Movie movie = new Movie(id, "Interstellar", 169);

        // Assert: verificar el resultado
        assertEquals(id, movie.getId());
        assertEquals("Interstellar", movie.getTitle());
        assertEquals(169, movie.getDurationMinutes());
        assertTrue(movie.isActive());
    }

    @Test
    void shouldRejectNullTitle() {

        assertThrows(IllegalArgumentException.class,
                () -> new Movie(UUID.randomUUID(), null, 120));
    }

    @Test
    void shouldRejectBlankTitle() {

        assertThrows(IllegalArgumentException.class,
                () -> new Movie(UUID.randomUUID(), "   ", 120));
    }

    @Test
    void shouldRejectInvalidDuration() {

        assertThrows(IllegalArgumentException.class,
                () -> new Movie(UUID.randomUUID(), "Interstellar", 0));

        assertThrows(IllegalArgumentException.class,
                () -> new Movie(UUID.randomUUID(), "Interstellar", -10));
    }

    @Test
    void shouldConsiderMoviesWithSameIdAsEqual() {

        UUID id = UUID.randomUUID();

        Movie movie1 = new Movie(id, "Interstellar", 169);
        Movie movie2 = new Movie(id, "Inception", 148);

        assertEquals(movie1, movie2);
        assertEquals(movie1.hashCode(), movie2.hashCode());
    }
}
