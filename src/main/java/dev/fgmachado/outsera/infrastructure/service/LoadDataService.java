package dev.fgmachado.outsera.infrastructure.service;

import com.opencsv.bean.CsvToBeanBuilder;
import dev.fgmachado.outsera.domain.service.MovieService;
import dev.fgmachado.outsera.infrastructure.converter.MovieConverter;
import dev.fgmachado.outsera.infrastructure.dto.MovieDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static java.util.Objects.requireNonNull;

@Service
@RequiredArgsConstructor
public class LoadDataService {

    private final MovieService movieService;

    public void loadDataFromFile() {
        InputStreamReader reader = new InputStreamReader(
                requireNonNull(getClass().getResourceAsStream("/files/movielist.csv"))
        );

        List<MovieDto> movies = new CsvToBeanBuilder<MovieDto>(reader)
                .withType(MovieDto.class)
                .withIgnoreEmptyLine(true)
                .withThrowExceptions(false)
                .withSeparator(';')
                .build()
                .parse();

        movieService.deleteAll();

        movieService.saveAll(movies.stream().map(MovieConverter::from).toList());
    }


}
