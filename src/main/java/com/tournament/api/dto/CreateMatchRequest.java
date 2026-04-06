package com.tournament.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateMatchRequest {

    @NotBlank(message = "Сезон обязателен")
    private String season;

    @NotNull(message = "Дата матча обязательна")
    private LocalDate matchDate;

    @NotBlank(message = "Название команды хозяев обязательно")
    private String homeTeam;

    @NotBlank(message = "Название команды гостей обязательно")
    private String awayTeam;

    @NotNull(message = "Счет хозяев обязателен")
    @Min(value = 0, message = "Счет хозяев не может быть отрицательным")
    private Integer homeScore;

    @NotNull(message = "Счет гостей обязателен")
    @Min(value = 0, message = "Счет гостей не может быть отрицательным")
    private Integer awayScore;
}
