package dev.fgmachado.outsera.application.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AwardIntervalDtoTest {

    private final AwardIntervalItemDto item = AwardIntervalItemDto.builder().build();

    @Test
    void whenMinAndMaxIsNull() {
        AwardIntervalDto result = AwardIntervalDto.from(null, null);

        assertNotNull(result);
        assertTrue(result.min().isEmpty());
        assertTrue(result.max().isEmpty());
    }

    @Test
    void whenMinIsNull() {
        AwardIntervalDto result = AwardIntervalDto.from(null, item);

        assertNotNull(result);
        assertTrue(result.min().isEmpty());
        assertFalse(result.max().isEmpty());
    }

    @Test
    void whenMaxIsNull() {
        AwardIntervalDto result = AwardIntervalDto.from(item, null);

        assertNotNull(result);
        assertFalse(result.min().isEmpty());
        assertTrue(result.max().isEmpty());
    }

}