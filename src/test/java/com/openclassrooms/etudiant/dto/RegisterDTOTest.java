package com.openclassrooms.etudiant.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegisterDTOTest {

    @Test
    void shouldTestGettersSettersEqualsHashCodeAndToString() {
        RegisterDTO dto = new RegisterDTO();
        RegisterDTO sameDto = new RegisterDTO();
        RegisterDTO differentDto = new RegisterDTO();

        dto.setFirstName("Cedric");
        dto.setLastName("Roure");
        dto.setLogin("cedric");
        dto.setPassword("password");

        sameDto.setFirstName("Cedric");
        sameDto.setLastName("Roure");
        sameDto.setLogin("cedric");
        sameDto.setPassword("password");

        differentDto.setFirstName("Jean");
        differentDto.setLastName("Dupont");
        differentDto.setLogin("jean");
        differentDto.setPassword("other-password");

        assertEquals("Cedric", dto.getFirstName());
        assertEquals("Roure", dto.getLastName());
        assertEquals("cedric", dto.getLogin());
        assertEquals("password", dto.getPassword());

        assertEquals(dto, sameDto);
        assertNotEquals(dto, differentDto);
        assertNotEquals(dto, null);
        assertNotEquals(dto, "not a dto");
        assertEquals(dto.hashCode(), sameDto.hashCode());
        assertNotNull(dto.toString());
    }
}
