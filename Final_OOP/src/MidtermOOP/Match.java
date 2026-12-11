/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author asus
 */
import java.util.ArrayList;

public class Match implements IJoin {
    private int MatchId;
    private ArrayList<Team> Teams;
    private GameMap GameMap;
    private Team Winner;

    public Match(int matchId, GameMap gameMap) {
        MatchId = matchId;
        GameMap = gameMap;
        Teams = new ArrayList<Team>();
    }

    // a new match starts with no winner
    public void Start() {
        Winner = null;
    }

    public void AddTeam(Team team) {
        if (team != null && !Teams.contains(team)) {
            Teams.add(team);
        }
    }

    public void RemoveTeam(Team team) {
        Teams.remove(team);
    }

    public Team FindTeam(String name) {
        for (int i = 0; i < Teams.size(); i++) {
            if (Teams.get(i).getName().equals(name)) {
                return Teams.get(i);
            }
        }
        return null;
    }

    public int CountTeams() {
        return Teams.size();
    }

    public boolean IsDefeated() {
        for (int i = 0; i < Teams.size(); i++) {
            if (!Teams.get(i).IsDefeated()) {
                return false;
            }
        }
        return true;
    }

    // the winner is the only team that is not defeated
    public Team CheckWinner() {
        Team remaining = null;
        int alive = 0;
        for (int i = 0; i < Teams.size(); i++) {
            if (!Teams.get(i).IsDefeated()) {
                remaining = Teams.get(i);
                alive++;
            }
        }
        if (alive == 1) {
            Winner = remaining;
        } else {
            Winner = null;
        }
        return Winner;
    }

    // the player joins the first team that still has a free place
    @Override
    public void Join(Player player) {
        for (int i = 0; i < Teams.size(); i++) {
            if (Teams.get(i).CountPlayers() < Teams.get(i).getMaxPlayers()) {
                Teams.get(i).Join(player);
                return;
            }
        }
    }

    @Override
    public void Leave(Player player) {
        for (int i = 0; i < Teams.size(); i++) {
            Teams.get(i).Leave(player);
        }
    }

    public int getMatchId() {
        return MatchId;
    }

    public void setMatchId(int matchId) {
        MatchId = matchId;
    }

    public ArrayList<Team> getTeams() {
        return Teams;
    }

    public GameMap getGameMap() {
        return GameMap;
    }

    public void setGameMap(GameMap gameMap) {
        GameMap = gameMap;
    }

    public Team getWinner() {
        return Winner;
    }
}
