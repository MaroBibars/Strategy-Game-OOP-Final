package files;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 *
 * @author kenzyelsebaie
 */
public class BinaryFiles {

    public static final String FileName = "games.bin";

    private BinaryFiles() {
    }

    public static ArrayList<GameSave> LoadAll() {
        ArrayList<GameSave> games = new ArrayList<GameSave>();
        try {
            ObjectInputStream Inp = new ObjectInputStream(new FileInputStream(FileName));
            games = (ArrayList<GameSave>) Inp.readObject();
            Inp.close();
        } catch (Exception e) {
        }
        return games;
    }

    public static boolean SaveAll(ArrayList<GameSave> games) {
        try {
            ObjectOutputStream Bin = new ObjectOutputStream(new FileOutputStream(FileName));
            Bin.writeObject(games);
            Bin.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean SaveGame(GameSave save) {
        ArrayList<GameSave> games = LoadAll();
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).PlayerName.equals(save.PlayerName)) {
                games.set(i, save);
                return SaveAll(games);
            }
        }
        games.add(save);
        return SaveAll(games);
    }

    public static GameSave LoadGame(String playerName) {
        ArrayList<GameSave> games = LoadAll();
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).PlayerName.equals(playerName)) {
                return games.get(i);
            }
        }
        return null;
    }
}
