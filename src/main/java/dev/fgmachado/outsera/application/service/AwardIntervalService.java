package dev.fgmachado.outsera.application.service;

import dev.fgmachado.outsera.application.dto.AwardIntervalDto;
import dev.fgmachado.outsera.application.dto.AwardIntervalItemDto;
import dev.fgmachado.outsera.domain.entity.Movie;
import dev.fgmachado.outsera.domain.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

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

        List<AwardIntervalItemDto> minList = intervals.stream()
                .sorted(Comparator.comparing(AwardIntervalItemDto::interval))
                .limit(2L)
                .toList();

        List<AwardIntervalItemDto> maxList = intervals.stream()
                .sorted(Comparator.comparing(AwardIntervalItemDto::interval).reversed())
                .limit(2L)
                .sorted(Comparator.comparing(AwardIntervalItemDto::interval))
                .toList();

        return new AwardIntervalDto(minList, maxList);
    }
}
