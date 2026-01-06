package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.Player;
import com.codegnan.factories.ConnectionFactory;

public class PlayerDaoImpl implements PlayerDao {

	@Override
	public String save(Player player) {

	    String status = "failure";
	    String sql = "INSERT INTO players (pname, sport, team) VALUES (?, ?, ?)";

	    try (Connection con = ConnectionFactory.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, player.getPname());
	        ps.setString(2, player.getSport());
	        ps.setString(3, player.getTeam());

	        if (ps.executeUpdate() == 1) {
	            status = "success";
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return status;
	}



	@Override
	public Player findById(int pid) {

	    Player player = null;

	    try (Connection con = ConnectionFactory.getConnection();
	         PreparedStatement ps =
	             con.prepareStatement("SELECT * FROM players WHERE pid=?")) {

	        ps.setInt(1, pid);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            player = new Player();
	            player.setPid(rs.getInt("pid"));
	            player.setPname(rs.getString("pname"));
	            player.setSport(rs.getString("sport"));
	            player.setTeam(rs.getString("team"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return player;
	}


    @Override
    public List<Player> findAll() {
        List<Player> players = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("select * from players");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Player p = new Player();
                p.setPid(rs.getInt("pid"));
                p.setPname(rs.getString("pname"));
                p.setSport(rs.getString("sport"));
                p.setTeam(rs.getString("team"));
                players.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return players;
    }

    @Override
    public String update(Player player) {
        String status = "failure";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(
                             "update players set pname=?, sport=?, team=? where pid=?")) {

            ps.setString(1, player.getPname());
            ps.setString(2, player.getSport());
            ps.setString(3, player.getTeam());
            ps.setInt(4, player.getPid());

            if (ps.executeUpdate() == 1) {
                status = "success";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public String deleteById(int pid) {
        String status = "failure";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("delete from players where pid=?")) {

            ps.setInt(1, pid);

            if (ps.executeUpdate() == 1) {
                status = "success";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
