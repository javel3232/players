package com.player.player.domain.service;

import com.player.player.domain.model.Player;

public class PlayerDomainService {

    public void validatePlayer(Player player) {
        if (player.getFirstName() == null || player.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (player.getLastName() == null || player.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("Last name is required");
        }
        if (player.getPosition() == null || player.getPosition().trim().isEmpty()) {
            throw new IllegalArgumentException("Position is required");
        }
        if (player.getJerseyNumber() != null && (player.getJerseyNumber() < 1 || player.getJerseyNumber() > 99)) {
            throw new IllegalArgumentException("Jersey number must be between 1 and 99");
        }
    }

    public boolean canPlayerChangeTeam(Player player) {
        return true;
    }
}