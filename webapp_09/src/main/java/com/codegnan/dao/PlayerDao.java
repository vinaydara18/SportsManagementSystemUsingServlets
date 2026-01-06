package com.codegnan.dao;

import java.util.List;
import com.codegnan.dto.Player;

public interface PlayerDao {

    public String save(Player player);

    public Player findById(int pid);

    public List<Player> findAll();

    public String update(Player player);

    public String deleteById(int pid);
}
