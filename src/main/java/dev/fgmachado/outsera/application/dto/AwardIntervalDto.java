package dev.fgmachado.outsera.application.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record AwardIntervalDto(List<AwardIntervalItemDto> min, List<AwardIntervalItemDto> max) {
}
