package com.openclassrooms.etudiant.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentDTOTest {

    @Test
    void shouldTestGettersSettersEqualsHashCodeAndToString() {
        StudentDTO dto = new StudentDTO();
        StudentDTO sameDto = new StudentDTO();
        StudentDTO differentDto = new StudentDTO();

        dto.setId(1L);
        dto.setFirstName("Cedric");
        dto.setLastName("Roure");
        dto.setEmail("test@test.com");

        sameDto.setId(1L);
        sameDto.setFirstName("Cedric");
        sameDto.setLastName("Roure");
        sameDto.setEmail("test@test.com");

        differentDto.setId(2L);
        differentDto.setFirstName("Jean");
        differentDto.setLastName("Dupont");
        differentDto.setEmail("jean@test.com");

        assertEquals(1L, dto.getId());
        assertEquals("Cedric", dto.getFirstName());
        assertEquals("Roure", dto.getLastName());
        assertEquals("test@test.com", dto.getEmail());

        assertEquals(dto, sameDto);
        assertNotEquals(dto, differentDto);
        assertNotEquals(dto, null);
        assertNotEquals(dto, "not a dto");
        assertEquals(dto.hashCode(), sameDto.hashCode());
        assertNotNull(dto.toString());
    }
}
