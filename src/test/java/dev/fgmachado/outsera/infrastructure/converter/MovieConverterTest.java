package dev.fgmachado.outsera.infrastructure.converter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovieConverterTest {

    @Test
    void fromWhenMovieIsNull() {
        assertThrows(NullPointerException.class, () -> MovieConverter.from(null));
    }

    @Test
    void splitMultipleItemsWhenValueIsNullOrEmpty() {
        assertTrue(MovieConverter.splitMultipleItems(null).isEmpty());
        assertTrue(MovieConverter.splitMultipleItems("").isEmpty());
    }
}