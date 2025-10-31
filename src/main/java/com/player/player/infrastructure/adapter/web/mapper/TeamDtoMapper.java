package com.player.player.infrastructure.adapter.web.mapper;

import com.player.player.domain.model.Team;
import com.player.player.infrastructure.adapter.web.dto.TeamDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeamDtoMapper {
    @Mapping(target = "players", ignore = true)
    TeamDto toDto(Team team);
    
    @Mapping(target = "players", ignore = true)
    Team toDomain(TeamDto dto);
}