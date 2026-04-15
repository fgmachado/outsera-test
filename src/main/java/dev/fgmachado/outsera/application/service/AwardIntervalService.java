package dev.fgmachado.outsera.application.service;

import dev.fgmachado.outsera.application.dto.AwardIntervalDto;
import dev.fgmachado.outsera.application.dto.AwardIntervalItemDto;
import dev.fgmachado.outsera.domain.entity.Movie;
import dev.fgmachado.outsera.domain.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;

@Service
@RequiredArgsConstructor
public class AwardIntervalService {

    private final MovieService movieService;

    public AwardIntervalDto awardsIntervals() {
        List<Movie> movies = movieService.findAll();

        Map<String, List<Integer>> producerWins = movies.stream()
                .filter(Movie::isWinner)
                .flatMap(movie -> movie.getProducers().stream()
                        .map(producer -> Map.entry(producer, movie.getYear())))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));

        List<AwardIntervalItemDto> intervals = new ArrayList<>();

        for (Map.Entry<String, List<Integer>> entry : producerWins.entrySet()) {
            String producer = entry.getKey();
            List<Integer> years = entry.getValue();

            if (years.size() < 2) continue;

            Collections.sort(years);

            for (int i = 1; i < years.size(); i++) {
                int previous = years.get(i - 1);
                int current = years.get(i);

                intervals.add(new AwardIntervalItemDto(
                        producer,
                        current - previous,
                        previous,
                        current
                ));
            }
        }

        AwardIntervalItemDto min = intervals.stream()
                .min(comparing(AwardIntervalItemDto::interval))
                .orElse(null);

        AwardIntervalItemDto max = intervals.stream()
                .max(comparing(AwardIntervalItemDto::interval))
                .orElse(null);

        return AwardIntervalDto.from(min, max);
    }
}
