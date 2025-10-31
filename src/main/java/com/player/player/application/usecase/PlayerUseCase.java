package com.player.player.application.usecase;

import com.player.player.domain.model.Player;
import com.player.player.application.port.in.PlayerUseCasePort;
import com.player.player.application.port.out.PlayerRepository;
import com.player.player.application.port.out.TeamRepository;
import com.player.player.domain.service.PlayerDomainService;
import com.player.player.domain.service.PlayerTeamService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public class PlayerUseCase implements PlayerUseCasePort {
    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    private final PlayerDomainService domainService;
    private final PlayerTeamService playerTeamService;

    public PlayerUseCase(PlayerRepository playerRepository, TeamRepository teamRepository, PlayerDomainService domainService, PlayerTeamService playerTeamService) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
        this.domainService = domainService;
        this.playerTeamService = playerTeamService;
    }

    public Mono<Player> createPlayer(Player player) {
        return Mono.fromRunnable(() -> validatePlayer(player))
                .then(assignTeamIfPresent(player))
                .then(playerRepository.save(player));
    }

    private Mono<Void> assignTeamIfPresent(Player player) {
        return Mono.justOrEmpty(player.getTeam())
                .filter(team -> team.getId() != null)
                .flatMap(team -> teamRepository.findById(team.getId())
                        .switchIfEmpty(Mono.error(new IllegalArgumentException("Team not found")))
                        .doOnNext(foundTeam -> playerTeamService.assignPlayerToTeam(player, foundTeam)))
                .then();
    }

    public Mono<Player> getPlayerById(Long id) {
        return playerRepository.findById(id);
    }

    public Flux<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Flux<Player> getPlayersByTeam(Long teamId) {
        return playerRepository.findByTeamId(teamId);
    }

    public Mono<Player> updatePlayer(Long id, Player updatedPlayer) {
        return playerRepository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Player not found")))
                .map(existingPlayer -> {
                    updatedPlayer.setId(id);
                    return updatedPlayer;
                })
                .doOnNext(this::validatePlayer)
                .flatMap(playerRepository::save);
    }

    public Mono<Void> deletePlayer(Long id) {
        return playerRepository.existsById(id)
                .filter(exists -> exists)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Player not found")))
                .then(playerRepository.deleteById(id));
    }

    private void validatePlayer(Player player) {
        domainService.validatePlayer(player);
    }
}