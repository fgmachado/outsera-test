package dev.fgmachado.outsera.application.dto;

import lombok.Builder;

@Builder
public record AwardIntervalItemDto(
        String producer, Integer interval,
        Integer previousWin,
        Integer followingWin
) {
}
