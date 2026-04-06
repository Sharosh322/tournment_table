package com.tournament.api.service;

import com.tournament.api.dto.CreateMatchRequest;
import com.tournament.api.dto.MatchResponse;
import com.tournament.api.entity.MatchEntity;
import com.tournament.api.exception.BadRequestException;
import com.tournament.api.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;

    @Transactional
    public MatchResponse createMatch(CreateMatchRequest request) {
        validateRequest(request);

        boolean exists = matchRepository.existsBySeasonAndMatchDateAndHomeTeamAndAwayTeam(
                request.getSeason(),
                request.getMatchDate(),
                request.getHomeTeam(),
                request.getAwayTeam()
        );

        if (exists) {
            throw new BadRequestException("Матч с такими параметрами уже существует");
        }

        MatchEntity saved = matchRepository.save(MatchEntity.builder()
                .season(request.getSeason())
                .matchDate(request.getMatchDate())
                .homeTeam(request.getHomeTeam())
                .awayTeam(request.getAwayTeam())
                .homeScore(request.getHomeScore())
                .awayScore(request.getAwayScore())
                .build());

        return MatchResponse.builder()
                .id(saved.getId())
                .season(saved.getSeason())
                .matchDate(saved.getMatchDate())
                .homeTeam(saved.getHomeTeam())
                .awayTeam(saved.getAwayTeam())
                .homeScore(saved.getHomeScore())
                .awayScore(saved.getAwayScore())
                .build();
    }

    private void validateRequest(CreateMatchRequest request) {
        if (request.getHomeTeam().trim().equalsIgnoreCase(request.getAwayTeam().trim())) {
            throw new BadRequestException("Команда хозяев и команда гостей не могут совпадать");
        }
    }
}
