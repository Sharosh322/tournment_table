package com.tournament.api.repository;

import com.tournament.api.entity.MatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MatchRepository extends JpaRepository<MatchEntity, Long> {

    List<MatchEntity> findBySeasonAndMatchDateLessThanEqual(String season, LocalDate date);

    boolean existsBySeasonAndMatchDateAndHomeTeamAndAwayTeam(
            String season,
            LocalDate matchDate,
            String homeTeam,
            String awayTeam
    );
}
