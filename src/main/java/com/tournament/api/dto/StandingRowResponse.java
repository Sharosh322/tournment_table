package com.tournament.api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StandingRowResponse {
    private String team;
    private int played;
    private int wins;
    private int draws;
    private int losses;
    private int goalsFor;
    private int goalsAgainst;
    private int goalDifference;
    private int points;
}
