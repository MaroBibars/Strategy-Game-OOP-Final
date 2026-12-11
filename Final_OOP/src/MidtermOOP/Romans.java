/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;
/**
 *
 * @author kenzyelsebaie
 */
public class Romans extends Civilization {
    private int WallBonus;

    public Romans() {
        super("Romans", 1.5, "Legion soldiers");
        this.WallBonus = 5;
    }

    public int getWallBonus() {
        return WallBonus;
    }

    public void setWallBonus(int WallBonus) {
        if (WallBonus >= 0) {
            this.WallBonus = WallBonus;
        }
    }

    public House BuildHouse(int X, int Y) {
        House h = new House(X, Y, 200, 60, 6, 6, "Stone");
        ApplyBonus(h);
        return h;
    }

    public Wall BuildWall(int X, int Y) {
        Wall w = new Wall(X, Y, 300, 80, 6, 1, 3 + WallBonus, "Stone");
        ApplyBonus(w);
        return w;
    }

    public void ApplyBonus(Entity e) {
        e.Health = e.Health + (WallBonus * 10);
    }

    public String toString() {
        return super.toString() + ", WallBonus " + WallBonus;
    }

    public boolean equals(Romans other) {
        if (super.equals(other) && WallBonus == other.WallBonus) {
            return true;
        }
        return false;
    }
}