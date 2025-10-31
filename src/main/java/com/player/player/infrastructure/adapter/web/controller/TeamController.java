package com.player.player.infrastructure.adapter.web.controller;

import com.player.player.application.port.in.TeamUseCasePort;
import com.player.player.infrastructure.adapter.web.dto.TeamDto;
import com.player.player.infrastructure.adapter.web.mapper.TeamDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {
    private final TeamUseCasePort teamUseCase;
    private final TeamDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<TeamDto> createTeam(@RequestBody TeamDto teamDto) {
        return Mono.fromCallable(() -> mapper.toDomain(teamDto))
                .flatMap(teamUseCase::createTeam)
                .map(mapper::toDto);
    }

    @GetMapping("/{id}")
    public Mono<TeamDto> getTeam(@PathVariable Long id) {
        return teamUseCase.getTeamById(id)
                .map(mapper::toDto);
    }

    @GetMapping
    public Flux<TeamDto> getAllTeams() {
        return teamUseCase.getAllTeams()
                .map(mapper::toDto);
    }

    @PutMapping("/{id}")
    public Mono<TeamDto> updateTeam(@PathVariable Long id, @RequestBody TeamDto teamDto) {
        return Mono.fromCallable(() -> mapper.toDomain(teamDto))
                .flatMap(team -> teamUseCase.updateTeam(id, team))
                .map(mapper::toDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteTeam(@PathVariable Long id) {
        return teamUseCase.deleteTeam(id);
    }


}