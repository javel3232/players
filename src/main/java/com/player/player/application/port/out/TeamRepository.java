package com.player.player.application.port.out;

import com.player.player.domain.model.Team;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TeamRepository {
    Mono<Team> save(Team team);
    Mono<Team> findById(Long id);
    Flux<Team> findAll();
    Mono<Void> deleteById(Long id);
    Mono<Boolean> existsById(Long id);
}