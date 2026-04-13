package dev.fgmachado.outsera.domain.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class MovieServiceTest {

    @Autowired
    private MovieService movieService;

    @Test
    void saveAllWhenMoviesIsNull() {
        assertThrows(NullPointerException.class, () -> movieService.saveAll(null));
    }
}