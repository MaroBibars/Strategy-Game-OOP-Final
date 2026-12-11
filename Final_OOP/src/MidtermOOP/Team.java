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

public class Team implements IDefeat, IJoin {
    private String Name;
    private String Color;
    private ArrayList<Player> Players;
    private int MaxPlayers;

    public Team(String name, String color, int maxPlayers) {
        Name = name;
        Color = color;
        MaxPlayers = maxPlayers;
        Players = new ArrayList<Player>();
    }

    @Override
    public void Join(Player player) {
        if (player != null && Players.size() < MaxPlayers && !Players.contains(player)) {
            Players.add(player);
        }
    }

    @Override
    public void Leave(Player player) { Players.remove(player); }

    public Player FindPlayer(String name) {
        for (int i = 0; i < Players.size(); i++) {
            if (Players.get(i).getName().equals(name)) {
                return Players.get(i);
            }
        }
        return null;
    }

    public int CountPlayers() { return Players.size(); }

    public int GetTeamScore() {
        int score = 0;
        for (int i = 0; i < Players.size(); i++) {
            score = score + Players.get(i).CalcScore();
        }
        return score;
    }

    @Override
    public boolean IsDefeated() {
        for (int i = 0; i < Players.size(); i++) {
            if (!Players.get(i).IsDefeated()) {
                return false;
            }
        }
        return true;   // no players, or all of them are defeated
    }

    public String getName() { return Name; }
    public void setName(String name) { Name = name; }
    public String getColor() { return Color; }
    public void setColor(String color) { Color = color; }
    public ArrayList<Player> getPlayers() { return Players; }
    public int getMaxPlayers() { return MaxPlayers; }
    public void setMaxPlayers(int maxPlayers) { MaxPlayers = maxPlayers; }
}
