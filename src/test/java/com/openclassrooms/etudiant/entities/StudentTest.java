package com.openclassrooms.etudiant.entities;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void shouldTestGettersSettersEqualsHashCodeAndToString() {
        LocalDateTime now = LocalDateTime.now();

        Student student = new Student();
        Student sameStudent = new Student();
        Student differentStudent = new Student();

        student.setId(1L);
        student.setFirstName("Cedric");
        student.setLastName("Roure");
        student.setEmail("test@test.com");
        student.setCreatedAt(now);
        student.setUpdatedAt(now);

        sameStudent.setId(1L);
        sameStudent.setFirstName("Cedric");
        sameStudent.setLastName("Roure");
        sameStudent.setEmail("test@test.com");
        sameStudent.setCreatedAt(now);
        sameStudent.setUpdatedAt(now);

        differentStudent.setId(2L);
        differentStudent.setFirstName("Jean");
        differentStudent.setLastName("Dupont");
        differentStudent.setEmail("jean@test.com");
        differentStudent.setCreatedAt(now.minusDays(1));
        differentStudent.setUpdatedAt(now.minusDays(1));

        assertEquals(1L, student.getId());
        assertEquals("Cedric", student.getFirstName());
        assertEquals("Roure", student.getLastName());
        assertEquals("test@test.com", student.getEmail());
        assertEquals(now, student.getCreatedAt());
        assertEquals(now, student.getUpdatedAt());

        assertEquals(student, sameStudent);
        assertNotEquals(student, differentStudent);
        assertNotEquals(student, null);
        assertNotEquals(student, "not a student");
        assertEquals(student.hashCode(), sameStudent.hashCode());
        assertNotNull(student.toString());
    }
}
