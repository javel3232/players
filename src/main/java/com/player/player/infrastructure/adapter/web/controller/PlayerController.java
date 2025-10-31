package com.player.player.infrastructure.adapter.web.controller;

import com.player.player.application.port.in.PlayerUseCasePort;
import com.player.player.infrastructure.adapter.web.dto.PlayerDto;
import com.player.player.infrastructure.adapter.web.mapper.PlayerDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {
    private final PlayerUseCasePort playerUseCase;
    private final PlayerDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PlayerDto> createPlayer(@RequestBody PlayerDto playerDto) {
        return Mono.fromCallable(() -> mapper.toDomain(playerDto))
                .flatMap(playerUseCase::createPlayer)
                .map(mapper::toDto);
    }

    @GetMapping("/{id}")
    public Mono<PlayerDto> getPlayer(@PathVariable Long id) {
        return playerUseCase.getPlayerById(id)
                .map(mapper::toDto);
    }

    @GetMapping
    public Flux<PlayerDto> getAllPlayers() {
        return playerUseCase.getAllPlayers()
                .map(mapper::toDto);
    }

    @GetMapping("/team/{teamId}")
    public Flux<PlayerDto> getPlayersByTeam(@PathVariable Long teamId) {
        return playerUseCase.getPlayersByTeam(teamId)
                .map(mapper::toDto);
    }

    @PutMapping("/{id}")
    public Mono<PlayerDto> updatePlayer(@PathVariable Long id, @RequestBody PlayerDto playerDto) {
        return Mono.fromCallable(() -> mapper.toDomain(playerDto))
                .flatMap(player -> playerUseCase.updatePlayer(id, player))
                .map(mapper::toDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deletePlayer(@PathVariable Long id) {
        return playerUseCase.deletePlayer(id);
    }


}