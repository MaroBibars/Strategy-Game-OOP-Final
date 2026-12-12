package game;

/**
 *
 * @author kenzyelsebaie
 */
public class ResourceBank {
    private int Food;
    private int Gold;

    public ResourceBank(int food, int gold) {
        Food = food;
        Gold = gold;
    }

    public synchronized void AddFood(int amount) {
        Food = Food + amount;
    }

    public synchronized void AddGold(int amount) {
        Gold = Gold + amount;
    }

    public synchronized boolean SpendFood(int amount) {
        if (Food >= amount) {
            Food = Food - amount;
            return true;
        }
        return false;
    }

    public synchronized boolean SpendGold(int amount) {
        if (Gold >= amount) {
            Gold = Gold - amount;
            return true;
        }
        return false;
    }

    public synchronized int getFood() {
        return Food;
    }

    public synchronized int getGold() {
        return Gold;
    }

    public synchronized void setFood(int food) {
        Food = food;
    }

    public synchronized void setGold(int gold) {
        Gold = gold;
    }
}
