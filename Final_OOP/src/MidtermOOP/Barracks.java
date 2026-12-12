package MidtermOOP;

import java.util.ArrayList;

/**
 *
 * @author kenzyelsebaie
 */
public class Barracks extends Building {
    private ArrayList<Unit> Queue;

    public Barracks(int X, int Y) {
        super(X, Y, 250, "Barracks", 120, 5);
        Queue = new ArrayList<Unit>();
    }

    public ArrayList<Unit> getQueue() {
        return Queue;
    }

    public void setQueue(ArrayList<Unit> Queue) {
        this.Queue = Queue;
    }

    public void Train(Unit u) {
        Queue.add(u);
    }

    public void LevelUp() {
        super.LevelUp();
    }

    public String toString() {
        return super.toString() + ", Soldiers in queue " + Queue.size();
    }

    public boolean equals(Barracks other) {
        if (super.equals(other) && Queue.size() == other.Queue.size()) {
            return true;
        }
        return false;
    }
}