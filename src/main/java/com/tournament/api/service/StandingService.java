package com.tournament.api.service;

import com.tournament.api.dto.StandingResponse;
import com.tournament.api.dto.StandingRowResponse;
import com.tournament.api.entity.MatchEntity;
import com.tournament.api.repository.MatchRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class StandingService {

    private final MatchRepository matchRepository;

    @Transactional(readOnly = true)
    public StandingResponse getStandings(String season, LocalDate date) {
        List<MatchEntity> matches = matchRepository.findBySeasonAndMatchDateLessThanEqual(season, date);
        Map<String, TeamStats> statsMap = new HashMap<>();

        for (MatchEntity match : matches) {
            TeamStats home = statsMap.computeIfAbsent(match.getHomeTeam(), TeamStats::new);
            TeamStats away = statsMap.computeIfAbsent(match.getAwayTeam(), TeamStats::new);

            home.played++;
            away.played++;

            home.goalsFor += match.getHomeScore();
            home.goalsAgainst += match.getAwayScore();

            away.goalsFor += match.getAwayScore();
            away.goalsAgainst += match.getHomeScore();

            if (match.getHomeScore() > match.getAwayScore()) {
                home.wins++;
                away.losses++;
                home.points += 3;
            } else if (match.getHomeScore() < match.getAwayScore()) {
                away.wins++;
                home.losses++;
                away.points += 3;
            } else {
                home.draws++;
                away.draws++;
                home.points++;
                away.points++;
            }
        }

        List<StandingRowResponse> rows = statsMap.values().stream()
                .sorted(Comparator
                        .comparingInt(TeamStats::getPoints).reversed()
                        .thenComparing(Comparator.comparingInt(TeamStats::getGoalDifference).reversed())
                        .thenComparing(Comparator.comparingInt(TeamStats::getGoalsFor).reversed())
                        .thenComparing(TeamStats::getTeam))
                .map(team -> StandingRowResponse.builder()
                        .team(team.team)
                        .played(team.played)
                        .wins(team.wins)
                        .draws(team.draws)
                        .losses(team.losses)
                        .goalsFor(team.goalsFor)
                        .goalsAgainst(team.goalsAgainst)
                        .goalDifference(team.getGoalDifference())
                        .points(team.points)
                        .build())
                .toList();

        return StandingResponse.builder()
                .season(season)
                .date(date)
                .teams(rows)
                .build();
    }

    @Getter
    private static class TeamStats {
        private final String team;
        private int played;
        private int wins;
        private int draws;
        private int losses;
        private int goalsFor;
        private int goalsAgainst;
        private int points;

        private TeamStats(String team) {
            this.team = team;
        }

        public int getGoalDifference() {
            return goalsFor - goalsAgainst;
        }
    }
}
