package com.openclassrooms.etudiant.handler;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailsTest {

    @Test
    void shouldTestConstructorsGettersSettersEqualsHashCodeAndToString() {
        LocalDateTime now = LocalDateTime.now();

        ErrorDetails error = new ErrorDetails(now, "message", "details");
        ErrorDetails sameError = new ErrorDetails(now, "message", "details");
        ErrorDetails differentError = new ErrorDetails(now.minusDays(1), "other", "other-details");

        assertEquals(now, error.getTimestamp());
        assertEquals("message", error.getMessage());
        assertEquals("details", error.getDetails());

        error.setMessage("new message");
        error.setDetails("new details");

        assertEquals("new message", error.getMessage());
        assertEquals("new details", error.getDetails());

        error.setMessage("message");
        error.setDetails("details");

        assertEquals(error, sameError);
        assertNotEquals(error, differentError);
        assertNotEquals(error, null);
        assertNotEquals(error, "not an error");
        assertEquals(error.hashCode(), sameError.hashCode());
        assertNotNull(error.toString());
    }

    @Test
    void shouldUseNoArgsConstructor() {
        LocalDateTime now = LocalDateTime.now();

        ErrorDetails error = new ErrorDetails();
        error.setTimestamp(now);
        error.setMessage("message");
        error.setDetails("details");

        assertEquals(now, error.getTimestamp());
        assertEquals("message", error.getMessage());
        assertEquals("details", error.getDetails());
    }
}
