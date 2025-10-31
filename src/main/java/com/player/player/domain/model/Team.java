package com.player.player.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Team {
    private Long id;
    private String name;
    private String city;
    private LocalDateTime foundedDate;
    private List<Player> players;

    public Team() {
        this.players = new ArrayList<>();
    }

    public Team(Long id, String name, String city, LocalDateTime foundedDate) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.foundedDate = foundedDate;
        this.players = new ArrayList<>();
    }

    public int getPlayerCount() {
        return players != null ? players.size() : 0;
    }

    public boolean hasPlayer(Player player) {
        return players != null && players.contains(player);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public LocalDateTime getFoundedDate() { return foundedDate; }
    public void setFoundedDate(LocalDateTime foundedDate) { this.foundedDate = foundedDate; }
    public List<Player> getPlayers() { return players; }
    public void setPlayers(List<Player> players) { this.players = players; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return Objects.equals(id, team.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}