package com.tournament.api.controller;

import com.tournament.api.dto.StandingResponse;
import com.tournament.api.service.StandingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/standings")
@RequiredArgsConstructor
@Tag(name = "Турнирная таблица", description = "Получение турнирной таблицы на заданную дату")
public class StandingController {

    private final StandingService standingService;

    @GetMapping
    @Operation(summary = "Получить турнирную таблицу по сезону и дате")
    public StandingResponse getStandings(
            @RequestParam String season,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return standingService.getStandings(season, date);
    }
}