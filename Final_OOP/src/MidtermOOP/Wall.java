/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public class Wall extends Building {
    private int Length;
    private int Thickness;
    private String Material;

    public Wall(int X, int Y, int Health, int Cost, int BuildTime, int Length, int Thickness, String Material) {
        super(X, Y, Health, Material + " Wall", Cost, BuildTime);
        this.Length = Length;
        this.Thickness = Thickness;
        this.Material = Material;
    }

    public int getLength() {
        return Length;
    }

    public void setLength(int Length) {
        if (Length > 0) {
            this.Length = Length;
        }
    }

    public int getThickness() {
        return Thickness;
    }

    public void setThickness(int Thickness) {
        if (Thickness >= 0) {
            this.Thickness = Thickness;
        }
    }

    public String getMaterial() {
        return Material;
    }

    public void setMaterial(String Material) {
        this.Material = Material;
    }
    
    public boolean BlockPath(){
        if (IsDestroyed())
            return false;
        return true;
    }

    public void TakeDamage(int Damage) {
        int RealDamage = Damage - Thickness;
        if (RealDamage < 0) {
            RealDamage = 0;
        }
        super.TakeDamage(RealDamage);
    }

    public void LevelUp() {
        super.LevelUp();
        Thickness++;
    }

    public String toString() {
        return super.toString() + ", Length " + Length + ", Thickness " + Thickness;
    }

    public boolean equals(Wall other) {
        if (super.equals(other) && Length == other.Length) {
            return true;
        }
        return false;
    }
}