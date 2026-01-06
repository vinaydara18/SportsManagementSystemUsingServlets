package com.codegnan.service;

import java.util.List;
import com.codegnan.dto.Player;

public interface PlayerService {

    public String addPlayer(Player player);

    public Player getPlayerById(int pid);

    public List<Player> getAllPlayers();

    public String updatePlayer(Player player);

    public String deletePlayer(int pid);
}
