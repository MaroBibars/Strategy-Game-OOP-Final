/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public abstract class Civilization implements IRank {
    private String Name;
    private double Bonus;
    private String UnitInfo;
    private int Wins;

    public Civilization(String Name, double Bonus, String UnitInfo) {
        this.Name = Name;
        this.Bonus = Bonus;
        this.UnitInfo = UnitInfo;
        this.Wins = 0;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public double getBonus() {
        return Bonus;
    }

    public void setBonus(double Bonus) {
        if (Bonus >= 0) {
            this.Bonus = Bonus;
        }
    }

    public String getUnitInfo() {
        return UnitInfo;
    }

    public void setUnitInfo(String UnitInfo) {
        this.UnitInfo = UnitInfo;
    }

    public int getWins() {
        return Wins;
    }

    public void setWins(int Wins) {
        if (Wins >= 0) {
            this.Wins = Wins;
        }
    }

    public Unit CreateUnit(int X, int Y) {
        Villager v = new Villager(X, Y, 50, Name + " Villager", 50, 2, 0);
        return v;
    }

    public Building CreateBuilding(String Type, int X, int Y) {
        Building b = null;
        if (Type.equals("Farm")) {
            b = new Farm(X, Y);
        } else if (Type.equals("Barracks")) {
            b = new Barracks(X, Y);
        } else if (Type.equals("Tower")) {
            b = new Tower(X, Y);
        }
        if (b != null) {
            ApplyBonus(b);
        }
        return b;
    }

    public abstract House BuildHouse(int X, int Y);

    public abstract Wall BuildWall(int X, int Y);

    public abstract void ApplyBonus(Entity e);

    public Wall BuildWall(int X1, int Y1, int X2, int Y2) {
        Wall w = BuildWall(X1, Y1);
        w.setLength(X2 - X1);
        return w;
    }

    public int CalcScore() {
        return Wins * 10;
    }

    public String toString() {
        return "Civilization: " + Name + ", Wins " + Wins;
    }

    public boolean equals(Civilization other) {
        if (Name.equals(other.Name)) {
            return true;
        }
        return false;
    }
}