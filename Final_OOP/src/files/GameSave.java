/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package files;

import java.io.Serializable;

/**
 *
 * @author kenzyelsebaie
 */
// the data of one player that we save in the binary file
public class GameSave implements Serializable {
    public String PlayerName;
    public String CivName;
    public int Level;
    public int Wins;
    public int Losses;
    public int Gold;
    public int Food;

    public GameSave() {
    }

    public GameSave(String playerName, String civName, int level, int wins, int losses, int gold, int food) {
        PlayerName = playerName;
        CivName = civName;
        Level = level;
        Wins = wins;
        Losses = losses;
        Gold = gold;
        Food = food;
    }

    public String toString() {
        return PlayerName + " (" + CivName + ") Level " + Level + ", Wins " + Wins + ", Losses " + Losses
                + ", Gold " + Gold + ", Food " + Food;
    }
}
