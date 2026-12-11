/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public class Vikings extends Civilization {
    private int RaidBonus;

    public Vikings() {
        super("Vikings", 1.3, "Sea raiders");
        this.RaidBonus = 15;
    }

    public int getRaidBonus() {
        return RaidBonus;
    }

    public void setRaidBonus(int RaidBonus) {
        if (RaidBonus >= 0) {
            this.RaidBonus = RaidBonus;
        }
    }

    public void Raid(Entity target) {
        target.TakeDamage(RaidBonus);
    }

    public House BuildHouse(int X, int Y) {
        House h = new House(X, Y, 120, 30, 3, 5, "Wood");
        ApplyBonus(h);
        return h;
    }

    public Wall BuildWall(int X, int Y) {
        Wall w = new Wall(X, Y, 150, 40, 3, 1, 2, "Wood");
        ApplyBonus(w);
        return w;
    }

    public void ApplyBonus(Entity e) {
        e.Health = e.Health + 10;
    }

    public String toString() {
        return super.toString() + ", RaidBonus " + RaidBonus;
    }

    public boolean equals(Vikings other) {
        if (super.equals(other) && RaidBonus == other.RaidBonus) {
            return true;
        }
        return false;
    }
}
