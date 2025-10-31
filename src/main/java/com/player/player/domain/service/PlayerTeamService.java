package com.player.player.domain.service;

import com.player.player.domain.model.Player;
import com.player.player.domain.model.Team;

public class PlayerTeamService {

    public void assignPlayerToTeam(Player player, Team team) {
        if (player == null || team == null) {
            throw new IllegalArgumentException("Player and Team cannot be null");
        }
        player.setTeam(team);
    }

    public void removePlayerFromTeam(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        player.setTeam(null);
    }

    public boolean canPlayerJoinTeam(Player player, Team team) {
        // Lógica de negocio: validaciones para que un jugador pueda unirse a un equipo
        return player != null && team != null;
    }
}