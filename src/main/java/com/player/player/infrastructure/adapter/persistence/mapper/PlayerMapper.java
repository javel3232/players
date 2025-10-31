package com.player.player.infrastructure.adapter.persistence.mapper;

import com.player.player.domain.model.Player;
import com.player.player.infrastructure.adapter.persistence.entity.PlayerJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PlayerMapper {
    @Mapping(target = "team", ignore = true)
    Player toDomain(PlayerJpaEntity entity);
    
    @Mapping(source = "team.id", target = "teamId")
    PlayerJpaEntity toEntity(Player domain);
}