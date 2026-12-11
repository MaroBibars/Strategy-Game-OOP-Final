/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public class Egyptians extends Civilization {
    private int NileFoodBonus;

    public Egyptians() {
        super("Egyptians", 1.2, "Nile warriors");
        this.NileFoodBonus = 3;
    }

    public int getNileFoodBonus() {
        return NileFoodBonus;
    }

    public void setNileFoodBonus(int NileFoodBonus) {
        if (NileFoodBonus >= 0) {
            this.NileFoodBonus = NileFoodBonus;
        }
    }

    public void FarmNile(Farm f) {
        f.setFoodRate(f.getFoodRate() + NileFoodBonus);
    }

    public House BuildHouse(int X, int Y) {
        House h = new House(X, Y, 80, 20, 2, 4, "Mud Brick");
        ApplyBonus(h);
        return h;
    }

    public Wall BuildWall(int X, int Y) {
        Wall w = new Wall(X, Y, 100, 30, 2, 1, 1, "Mud Brick");
        ApplyBonus(w);
        return w;
    }

    public void ApplyBonus(Entity e) {
        e.Health = e.Health + NileFoodBonus;
    }

    public String toString() {
        return super.toString() + ", NileFoodBonus " + NileFoodBonus;
    }

    public boolean equals(Egyptians other) {
        if (super.equals(other) && NileFoodBonus == other.NileFoodBonus) {
            return true;
        }
        return false;
    }
}
