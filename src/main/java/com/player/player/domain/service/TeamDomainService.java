package com.player.player.domain.service;

import com.player.player.domain.model.Team;

public class TeamDomainService {

    public void validateTeam(Team team) {
        if (team.getName() == null || team.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Team name is required");
        }
        if (team.getCity() == null || team.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("City is required");
        }
    }
}