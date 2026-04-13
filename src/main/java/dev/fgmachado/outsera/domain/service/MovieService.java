package dev.fgmachado.outsera.domain.service;

import dev.fgmachado.outsera.domain.entity.Movie;
import dev.fgmachado.outsera.domain.repository.MovieRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    public void saveAll(@NonNull List<Movie> movies) {
        movieRepository.saveAll(movies);
    }

    public void deleteAll() {
        movieRepository.deleteAll();
    }
}
