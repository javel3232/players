package com.player.player.application.port.in;

import com.player.player.domain.model.Team;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TeamUseCasePort {
    Mono<Team> createTeam(Team team);
    Mono<Team> getTeamById(Long id);
    Flux<Team> getAllTeams();
    Mono<Team> updateTeam(Long id, Team updatedTeam);
    Mono<Void> deleteTeam(Long id);
}