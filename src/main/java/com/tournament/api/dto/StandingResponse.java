package com.tournament.api.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class StandingResponse {
    private String season;
    private LocalDate date;
    private List<StandingRowResponse> teams;
}
