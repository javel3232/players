package com.player.player.infrastructure.adapter.web.mapper;

import com.player.player.domain.model.Player;
import com.player.player.infrastructure.adapter.web.dto.PlayerDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PlayerDtoMapper {
    @Mapping(source = "team.id", target = "teamId")
    @Mapping(source = "team.name", target = "teamName")
    PlayerDto toDto(Player player);
    
    @Mapping(source = "teamId", target = "team.id")
    @Mapping(target = "team.name", ignore = true)
    @Mapping(target = "team.city", ignore = true)
    @Mapping(target = "team.foundedDate", ignore = true)
    @Mapping(target = "team.players", ignore = true)
    Player toDomain(PlayerDto dto);
}