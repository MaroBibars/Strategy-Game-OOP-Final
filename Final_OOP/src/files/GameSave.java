package files;

import java.io.Serializable;

/**
 *
 * @author kenzyelsebaie
 */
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
