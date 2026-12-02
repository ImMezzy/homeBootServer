package rut.home.tournaments.services;

import rut.home.tournaments.dto.PlayerSummary;
import rut.home.tournaments.dto.AddPlayerDto;

import java.util.List;

public interface PlayerService {
    List<PlayerSummary> allPlayers();

    void addPlayer(AddPlayerDto form);
}
