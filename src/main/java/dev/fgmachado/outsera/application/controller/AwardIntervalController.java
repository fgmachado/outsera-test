package dev.fgmachado.outsera.application.controller;

import dev.fgmachado.outsera.application.dto.AwardIntervalDto;
import dev.fgmachado.outsera.application.service.AwardIntervalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/awards")
@Tag(name = "Awards", description = "Awards management")
public class AwardIntervalController {

    private final AwardIntervalService awardIntervalService;

    @GetMapping("/intervals")
    @Operation(description = "Obtain the prize intervals")
    public AwardIntervalDto awardsIntervals() {
        return awardIntervalService.awardsIntervals();
    }
}
