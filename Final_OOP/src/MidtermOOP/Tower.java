/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public class Tower extends Building implements IAttack {
    private int Arrows;
    private int Range;

    public Tower(int X, int Y) {
        super(X, Y, 300, "Tower", 150, 6);
        this.Arrows = 20;
        this.Range = 5;
    }

    public int getArrows() {
        return Arrows;
    }

    public void setArrows(int Arrows) {
        if (Arrows >= 0) {
            this.Arrows = Arrows;
        }
    }

    public int getRange() {
        return Range;
    }

    public void setRange(int Range) {
        if (Range > 0) {
            this.Range = Range;
        }
    }

    public void Attack(Entity target) {
        if (Arrows > 0) {
            Arrows--;
            target.TakeDamage(10 * getLevel());
        }
    }

    public void LevelUp() {
        super.LevelUp();
        Arrows = Arrows + 10;
        Range++;
    }

    public String toString() {
        return super.toString() + ", Arrows " + Arrows + ", Range " + Range;
    }

    public boolean equals(Tower other) {
        if (super.equals(other) && Range == other.Range) {
            return true;
        }
        return false;
    }
}