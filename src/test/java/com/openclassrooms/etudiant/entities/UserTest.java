package com.openclassrooms.etudiant.entities;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldTestGettersSettersEqualsHashCodeToStringAndUserDetailsMethods() {
        LocalDateTime now = LocalDateTime.now();

        User user = new User();
        User sameUser = new User();
        User differentUser = new User();

        user.setId(1L);
        user.setFirstName("Cedric");
        user.setLastName("Roure");
        user.setLogin("cedric");
        user.setPassword("password");
        user.setCreated_at(now);
        user.setUpdated_at(now);

        sameUser.setId(1L);
        sameUser.setFirstName("Cedric");
        sameUser.setLastName("Roure");
        sameUser.setLogin("cedric");
        sameUser.setPassword("password");
        sameUser.setCreated_at(now);
        sameUser.setUpdated_at(now);

        differentUser.setId(2L);
        differentUser.setFirstName("Jean");
        differentUser.setLastName("Dupont");
        differentUser.setLogin("jean");
        differentUser.setPassword("other-password");
        differentUser.setCreated_at(now.minusDays(1));
        differentUser.setUpdated_at(now.minusDays(1));

        assertEquals(1L, user.getId());
        assertEquals("Cedric", user.getFirstName());
        assertEquals("Roure", user.getLastName());
        assertEquals("cedric", user.getLogin());
        assertEquals("password", user.getPassword());
        assertEquals(now, user.getCreated_at());
        assertEquals(now, user.getUpdated_at());

        assertEquals("cedric", user.getUsername());
        assertTrue(user.getAuthorities().isEmpty());
        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
        assertTrue(user.isEnabled());

        assertEquals(user, sameUser);
        assertNotEquals(user, differentUser);
        assertNotEquals(user, null);
        assertNotEquals(user, "not a user");
        assertEquals(user.hashCode(), sameUser.hashCode());
        assertNotNull(user.toString());
    }

    @Test
    void shouldUseAllArgsConstructor() {
        LocalDateTime now = LocalDateTime.now();

        User user = new User(
                1L,
                "Cedric",
                "Roure",
                "cedric",
                "password",
                now,
                now
        );

        assertEquals(1L, user.getId());
        assertEquals("Cedric", user.getFirstName());
        assertEquals("Roure", user.getLastName());
        assertEquals("cedric", user.getLogin());
        assertEquals("password", user.getPassword());
        assertEquals(now, user.getCreated_at());
        assertEquals(now, user.getUpdated_at());
    }
}
