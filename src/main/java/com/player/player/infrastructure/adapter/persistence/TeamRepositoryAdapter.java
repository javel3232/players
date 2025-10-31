package com.player.player.infrastructure.adapter.persistence;

import com.player.player.domain.model.Team;
import com.player.player.application.port.out.TeamRepository;
import com.player.player.infrastructure.adapter.persistence.mapper.TeamMapper;
import com.player.player.infrastructure.adapter.persistence.entity.TeamJpaEntity;
import com.player.player.infrastructure.adapter.persistence.repository.TeamJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class TeamRepositoryAdapter implements TeamRepository {
    private final TeamJpaRepository jpaRepository;
    private final TeamMapper mapper;

    @Override
    public Mono<Team> save(Team team) {
        return Mono.fromCallable(() -> mapper.toEntity(team))
                .flatMap(jpaRepository::save)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Team> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Team> findAll() {
        return jpaRepository.findAll()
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