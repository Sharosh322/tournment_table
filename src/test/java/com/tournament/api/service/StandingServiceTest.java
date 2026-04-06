package com.tournament.api.service;

import com.tournament.api.entity.MatchEntity;
import com.tournament.api.repository.MatchRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StandingServiceTest {

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private StandingService standingService;

    @Test
    void shouldCalculateStandingsCorrectly() {
        List<MatchEntity> matches = List.of(
                MatchEntity.builder()
                        .id(1L)
                        .season("2025/2026")
                        .matchDate(LocalDate.of(2026, 3, 1))
                        .homeTeam("Spartak")
                        .awayTeam("Zenit")
                        .homeScore(2)
                        .awayScore(1)
                        .build(),
                MatchEntity.builder()
                        .id(2L)
                        .season("2025/2026")
                        .matchDate(LocalDate.of(2026, 3, 5))
                        .homeTeam("Zenit")
                        .awayTeam("CSKA")
                        .homeScore(0)
                        .awayScore(0)
                        .build(),
                MatchEntity.builder()
                        .id(3L)
                        .season("2025/2026")
                        .matchDate(LocalDate.of(2026, 3, 10))
                        .homeTeam("CSKA")
                        .awayTeam("Spartak")
                        .homeScore(1)
                        .awayScore(3)
                        .build()
        );

        when(matchRepository.findBySeasonAndMatchDateLessThanEqual(
                "2025/2026",
                LocalDate.of(2026, 3, 20)
        )).thenReturn(matches);

        var response = standingService.getStandings("2025/2026", LocalDate.of(2026, 3, 20));

        assertEquals(3, response.getTeams().size());

        var first = response.getTeams().get(0);
        assertEquals("Spartak", first.getTeam());
        assertEquals(2, first.getPlayed());
        assertEquals(2, first.getWins());
        assertEquals(0, first.getDraws());
        assertEquals(0, first.getLosses());
        assertEquals(6, first.getPoints());
    }
}
