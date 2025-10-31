package com.player.player.infrastructure.adapter.persistence.repository;

import com.player.player.infrastructure.adapter.persistence.entity.PlayerJpaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface PlayerJpaRepository extends ReactiveCrudRepository<PlayerJpaEntity, Long> {
    Flux<PlayerJpaEntity> findByTeamId(Long teamId);
}