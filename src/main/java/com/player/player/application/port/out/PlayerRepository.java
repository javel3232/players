package com.player.player.application.port.out;

import com.player.player.domain.model.Player;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PlayerRepository {
    Mono<Player> save(Player player);
    Mono<Player> findById(Long id);
    Flux<Player> findAll();
    Flux<Player> findByTeamId(Long teamId);
    Mono<Void> deleteById(Long id);
    Mono<Boolean> existsById(Long id);
}