/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

/**
 *
 * @author kenzyelsebaie
 */
// shared object between the threads and the game
// all the methods are synchronized so two threads can not change the food or gold at the same time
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
