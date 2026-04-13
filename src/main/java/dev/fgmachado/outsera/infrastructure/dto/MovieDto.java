package dev.fgmachado.outsera.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieDto {

    private int year;
    private String title;
    private String studios;
    private String producers;
    private boolean winner;
}
