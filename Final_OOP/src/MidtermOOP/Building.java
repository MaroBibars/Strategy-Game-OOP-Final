/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public abstract class Building extends Entity implements ILevelUp, IUpgradable {

    private int Level;
    private int BuildTime;

    public Building(int X, int Y, int Health, String Description, int Cost, int BuildTime) {
        super(X, Y, Health, Description, Cost);
        this.Level = 1;
        this.BuildTime = BuildTime;
    }

    public int getLevel() {
        return Level;
    }

    public void setLevel(int Level) {
        if (Level > 0) {
            this.Level = Level;
        }
    }

    public int getBuildTime() {
        return BuildTime;
    }

    public void setBuildTime(int BuildTime) {
        if (BuildTime > 0) {
            this.BuildTime = BuildTime;
        }
    }

    public void LevelUp() {
        Level++;
        Health = Health + 50;
        
    }

    public void Repair() {
        Health = Health + (20 * Level);
        
    }

    public void TakeDamage(int Damage) {
        super.TakeDamage(Damage);
        
    }

    public void ApplyUpgrade(Upgrade u) {
        u.Apply(this);
        
    }

    public String toString() {
        return "Building: " + Description + ", Level " + Level + ", Health " + Health
                + ", at (" + X + "," + Y + ")";
    }

    public boolean equals(Building other) {
        if (X == other.X && Y == other.Y) {
            return true;
        }
        return false;
    }
}