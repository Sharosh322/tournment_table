create table matches (
    id bigserial primary key,
    season varchar(20) not null,
    match_date date not null,
    home_team varchar(100) not null,
    away_team varchar(100) not null,
    home_score integer not null check (home_score >= 0),
    away_score integer not null check (away_score >= 0)
);

create index idx_matches_season_date on matches (season, match_date);

create unique index uq_match_identity
    on matches (season, match_date, home_team, away_team);
