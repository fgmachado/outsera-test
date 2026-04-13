package dev.fgmachado.outsera.infrastructure.converter;

import dev.fgmachado.outsera.domain.entity.Movie;
import dev.fgmachado.outsera.infrastructure.dto.MovieDto;
import lombok.NonNull;
import lombok.experimental.UtilityClass;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@UtilityClass
public class MovieConverter {

    public static Movie from(@NonNull MovieDto movieDto) {
        return Movie.builder()
                .year(movieDto.getYear())
                .title(movieDto.getTitle())
                .studios(splitMultipleItems(movieDto.getStudios()))
                .producers(splitMultipleItems(movieDto.getProducers()))
                .winner(movieDto.isWinner())
                .build();
    }

    public static List<String> splitMultipleItems(String value) {
        if (!StringUtils.hasLength(value)) {
            return Collections.emptyList();
        }

        return Arrays.stream(value.replace(" and ", ",").split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }
}
