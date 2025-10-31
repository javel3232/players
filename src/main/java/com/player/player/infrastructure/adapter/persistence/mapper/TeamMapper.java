package com.player.player.infrastructure.adapter.persistence.mapper;

import com.player.player.domain.model.Team;
import com.player.player.infrastructure.adapter.persistence.entity.TeamJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeamMapper {
    @Mapping(target = "players", ignore = true)
    Team toDomain(TeamJpaEntity entity);
    
    TeamJpaEntity toEntity(Team domain);
}