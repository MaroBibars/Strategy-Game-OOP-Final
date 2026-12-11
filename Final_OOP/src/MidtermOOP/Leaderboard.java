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

public class Leaderboard {
    private String Title;
    private ArrayList<Player> Players;
    private int MaxEntries;

    public Leaderboard(String title, int maxEntries) {
        Title = title;
        MaxEntries = maxEntries;
        Players = new ArrayList<Player>();
    }

    public void AddPlayer(Player player) {
        if (player != null && !Players.contains(player) && Players.size() < MaxEntries) {
            Players.add(player);
            Sort();
        }
    }

    public void RemovePlayer(Player player) {
        Players.remove(player);
    }

    public Player FindPlayer(String name) {
        for (int i = 0; i < Players.size(); i++) {
            if (Players.get(i).getName().equals(name)) {
                return Players.get(i);
            }
        }
        return null;
    }

    public int CountPlayers() {
        return Players.size();
    }

    // the best n players
    public ArrayList<Player> GetTop(int n) {
        Sort();
        ArrayList<Player> top = new ArrayList<Player>();
        for (int i = 0; i < n && i < Players.size(); i++) {
            top.add(Players.get(i));
        }
        return top;
    }

    // highest score first: swap two players when they are in the wrong order (like reversing an array in lec1)
    public void Sort() {
        for (int i = 0; i < Players.size() - 1; i++) {
            for (int j = 0; j < Players.size() - 1 - i; j++) {
                if (Players.get(j).CalcScore() < Players.get(j + 1).CalcScore()) {
                    Player temp = Players.get(j);
                    Players.set(j, Players.get(j + 1));
                    Players.set(j + 1, temp);
                }
            }
        }
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public ArrayList<Player> getPlayers() {
        return Players;
    }

    public int getMaxEntries() {
        return MaxEntries;
    }

    public void setMaxEntries(int maxEntries) {
        if (maxEntries > 0) {
            MaxEntries = maxEntries;
        }
    }
}
