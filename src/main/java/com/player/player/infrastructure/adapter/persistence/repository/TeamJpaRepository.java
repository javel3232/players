package com.player.player.infrastructure.adapter.persistence.repository;

import com.player.player.infrastructure.adapter.persistence.entity.TeamJpaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamJpaRepository extends ReactiveCrudRepository<TeamJpaEntity, Long> {
}