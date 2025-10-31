package com.player.player.application.port.in;

import com.player.player.domain.model.Player;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PlayerUseCasePort {
    Mono<Player> createPlayer(Player player);
    Mono<Player> getPlayerById(Long id);
    Flux<Player> getAllPlayers();
    Flux<Player> getPlayersByTeam(Long teamId);
    Mono<Player> updatePlayer(Long id, Player updatedPlayer);
    Mono<Void> deletePlayer(Long id);
}