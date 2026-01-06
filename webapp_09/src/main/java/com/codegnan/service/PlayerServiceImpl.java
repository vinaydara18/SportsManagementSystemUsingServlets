package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.PlayerDao;
import com.codegnan.dao.PlayerDaoImpl;
import com.codegnan.dto.Player;

public class PlayerServiceImpl implements PlayerService {

    PlayerDao dao = new PlayerDaoImpl();

    @Override
    public String addPlayer(Player player) {
        return dao.save(player);
    }

    @Override
    public Player getPlayerById(int pid) {
        return dao.findById(pid);
    }

    @Override
    public List<Player> getAllPlayers() {
        return dao.findAll();
    }

    @Override
    public String updatePlayer(Player player) {
        return dao.update(player);
    }

    @Override
    public String deletePlayer(int pid) {
        return dao.deleteById(pid);
    }
}
