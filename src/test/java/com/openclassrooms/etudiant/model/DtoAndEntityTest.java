package com.openclassrooms.etudiant.model;

import com.openclassrooms.etudiant.dto.LoginRequestDTO;
import com.openclassrooms.etudiant.dto.RegisterDTO;
import com.openclassrooms.etudiant.dto.StudentDTO;
import com.openclassrooms.etudiant.entities.Student;
import com.openclassrooms.etudiant.entities.User;
import com.openclassrooms.etudiant.handler.ErrorDetails;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DtoAndEntityTest {

    @Test
    void shouldCreateAndReadStudentDto() {
        StudentDTO dto = new StudentDTO();

        dto.setId(1L);
        dto.setFirstName("Jean");
        dto.setLastName("Dupont");
        dto.setEmail("jean.dupont@test.fr");

        assertEquals(1L, dto.getId());
        assertEquals("Jean", dto.getFirstName());
        assertEquals("Dupont", dto.getLastName());
        assertEquals("jean.dupont@test.fr", dto.getEmail());
    }

    @Test
    void shouldCreateAndReadLoginRequestDto() {
        LoginRequestDTO dto = new LoginRequestDTO();

        dto.setLogin("TP2");
        dto.setPassword("kikopolo");

        assertEquals("TP2", dto.getLogin());
        assertEquals("kikopolo", dto.getPassword());
    }

    @Test
    void shouldCreateAndReadRegisterDto() {
        RegisterDTO dto = new RegisterDTO();

        dto.setFirstName("Jean");
        dto.setLastName("Dupont");
        dto.setLogin("jean.dupont");
        dto.setPassword("password");

        assertEquals("Jean", dto.getFirstName());
        assertEquals("Dupont", dto.getLastName());
        assertEquals("jean.dupont", dto.getLogin());
        assertEquals("password", dto.getPassword());
    }

    @Test
    void shouldCreateAndReadStudentEntity() {
        LocalDateTime now = LocalDateTime.now();

        Student student = new Student();
        student.setId(1L);
        student.setFirstName("Jean");
        student.setLastName("Dupont");
        student.setEmail("jean.dupont@test.fr");
        student.setCreatedAt(now);
        student.setUpdatedAt(now);

        assertEquals(1L, student.getId());
        assertEquals("Jean", student.getFirstName());
        assertEquals("Dupont", student.getLastName());
        assertEquals("jean.dupont@test.fr", student.getEmail());
        assertEquals(now, student.getCreatedAt());
        assertEquals(now, student.getUpdatedAt());
    }

    @Test
    void shouldCreateAndReadUserEntityAndUserDetailsMethods() {
        LocalDateTime now = LocalDateTime.now();

        User user = new User();
        user.setId(1L);
        user.setFirstName("Jean");
        user.setLastName("Dupont");
        user.setLogin("jean.dupont");
        user.setPassword("password");
        user.setCreated_at(now);
        user.setUpdated_at(now);

        assertEquals(1L, user.getId());
        assertEquals("Jean", user.getFirstName());
        assertEquals("Dupont", user.getLastName());
        assertEquals("jean.dupont", user.getLogin());
        assertEquals("password", user.getPassword());
        assertEquals(now, user.getCreated_at());
        assertEquals(now, user.getUpdated_at());

        assertEquals("jean.dupont", user.getUsername());
        assertTrue(user.getAuthorities().isEmpty());
        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
        assertTrue(user.isEnabled());
    }

    @Test
    void shouldCreateAndReadErrorDetails() {
        LocalDateTime now = LocalDateTime.now();

        ErrorDetails errorDetails = new ErrorDetails(now, "Message", "Details");

        assertEquals(now, errorDetails.getTimestamp());
        assertEquals("Message", errorDetails.getMessage());
        assertEquals("Details", errorDetails.getDetails());

        errorDetails.setMessage("Updated message");
        errorDetails.setDetails("Updated details");

        assertEquals("Updated message", errorDetails.getMessage());
        assertEquals("Updated details", errorDetails.getDetails());
    }
}
