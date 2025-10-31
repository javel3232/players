package com.player.player.infrastructure.adapter.persistence;

import com.player.player.domain.model.Player;
import com.player.player.application.port.out.PlayerRepository;
import com.player.player.infrastructure.adapter.persistence.mapper.PlayerMapper;

import com.player.player.infrastructure.adapter.persistence.repository.PlayerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class PlayerRepositoryAdapter implements PlayerRepository {
    private final PlayerJpaRepository jpaRepository;
    private final PlayerMapper mapper;

    @Override
    public Mono<Player> save(Player player) {
        return Mono.fromCallable(() -> mapper.toEntity(player))
                .flatMap(jpaRepository::save)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Player> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Player> findAll() {
        return jpaRepository.findAll()
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Player> findByTeamId(Long teamId) {
        return jpaRepository.findByTeamId(teamId)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return jpaRepository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}