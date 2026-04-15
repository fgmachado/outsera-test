package dev.fgmachado.outsera.application.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

import java.util.List;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AwardIntervalDto(List<AwardIntervalItemDto> min, List<AwardIntervalItemDto> max) {

    public static AwardIntervalDto from(AwardIntervalItemDto min, AwardIntervalItemDto max) {
        return AwardIntervalDto.builder()
                .min(min != null ? List.of(min) : List.of())
                .max(max != null ? List.of(max) : List.of())
                .build();
    }

}
