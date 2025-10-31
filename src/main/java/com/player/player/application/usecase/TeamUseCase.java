package com.player.player.application.usecase;

import com.player.player.domain.model.Team;
import com.player.player.application.port.in.TeamUseCasePort;
import com.player.player.application.port.out.TeamRepository;
import com.player.player.domain.service.TeamDomainService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class TeamUseCase implements TeamUseCasePort {
    private final TeamRepository teamRepository;
    private final TeamDomainService domainService;

    public TeamUseCase(TeamRepository teamRepository, TeamDomainService domainService) {
        this.teamRepository = teamRepository;
        this.domainService = domainService;
    }

    public Mono<Team> createTeam(Team team) {
        return Mono.fromRunnable(() -> validateTeam(team))
                .then(teamRepository.save(team));
    }

    public Mono<Team> getTeamById(Long id) {
        return teamRepository.findById(id);
    }

    public Flux<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Mono<Team> updateTeam(Long id, Team updatedTeam) {
        return teamRepository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Team not found")))
                .map(existingTeam -> {
                    updatedTeam.setId(id);
                    return updatedTeam;
                })
                .doOnNext(this::validateTeam)
                .flatMap(teamRepository::save);
    }

    public Mono<Void> deleteTeam(Long id) {
        return teamRepository.existsById(id)
                .filter(exists -> exists)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Team not found")))
                .then(teamRepository.deleteById(id));
    }

    private void validateTeam(Team team) {
        domainService.validateTeam(team);
    }
}