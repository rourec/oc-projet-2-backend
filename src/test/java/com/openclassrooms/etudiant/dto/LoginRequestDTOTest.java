package com.openclassrooms.etudiant.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginRequestDTOTest {

    @Test
    void shouldTestGettersSettersEqualsHashCodeAndToString() {
        LoginRequestDTO dto = new LoginRequestDTO();
        LoginRequestDTO sameDto = new LoginRequestDTO();
        LoginRequestDTO differentDto = new LoginRequestDTO();

        dto.setLogin("cedric");
        dto.setPassword("password");

        sameDto.setLogin("cedric");
        sameDto.setPassword("password");

        differentDto.setLogin("other");
        differentDto.setPassword("other-password");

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
