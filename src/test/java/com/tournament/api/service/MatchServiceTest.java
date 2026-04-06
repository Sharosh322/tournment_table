package com.tournament.api.service;

import com.tournament.api.dto.CreateMatchRequest;
import com.tournament.api.entity.MatchEntity;
import com.tournament.api.exception.BadRequestException;
import com.tournament.api.repository.MatchRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MatchServiceTest {

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private MatchService matchService;

    @Test
    void shouldCreateMatchSuccessfully() {
        CreateMatchRequest request = new CreateMatchRequest();
        request.setSeason("2025/2026");
        request.setMatchDate(LocalDate.of(2026, 3, 15));
        request.setHomeTeam("Spartak");
        request.setAwayTeam("Zenit");
        request.setHomeScore(2);
        request.setAwayScore(1);

        when(matchRepository.existsBySeasonAndMatchDateAndHomeTeamAndAwayTeam(
                anyString(), any(), anyString(), anyString()
        )).thenReturn(false);

        when(matchRepository.save(any(MatchEntity.class))).thenAnswer(invocation -> {
            MatchEntity entity = invocation.getArgument(0);
            entity.setId(1L);
            return entity;
        });

        var response = matchService.createMatch(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Spartak", response.getHomeTeam());
        assertEquals("Zenit", response.getAwayTeam());
        assertEquals(2, response.getHomeScore());
        assertEquals(1, response.getAwayScore());
    }

    @Test
    void shouldThrowWhenTeamsAreEqual() {
        CreateMatchRequest request = new CreateMatchRequest();
        request.setSeason("2025/2026");
        request.setMatchDate(LocalDate.of(2026, 3, 15));
        request.setHomeTeam("Spartak");
        request.setAwayTeam("Spartak");
        request.setHomeScore(1);
        request.setAwayScore(1);

        assertThrows(BadRequestException.class, () -> matchService.createMatch(request));
    }
}
