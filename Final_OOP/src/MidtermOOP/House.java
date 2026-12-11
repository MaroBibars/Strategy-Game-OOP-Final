/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MidtermOOP;

import java.util.ArrayList;

/**
 *
 * @author kenzyelsebaie
 */
public class House extends Building {
    private int Capacity;
    private ArrayList<Villager> Residents;
    private String Material;

    public House(int X, int Y, int Health, int Cost, int BuildTime, int Capacity, String Material) {
        super(X, Y, Health, Material + " House", Cost, BuildTime);
        this.Capacity = Capacity;
        this.Material = Material;
        Residents = new ArrayList<Villager>();
    }

    public int getCapacity() {
        return Capacity;
    }

    public void setCapacity(int Capacity) {
        if (Capacity > 0) {
            this.Capacity = Capacity;
        }
    }

    public ArrayList<Villager> getResidents() {
        return Residents;
    }

    public void setResidents(ArrayList<Villager> Residents) {
        this.Residents = Residents;
    }

    public String getMaterial() {
        return Material;
    }

    public void setMaterial(String Material) {
        this.Material = Material;
    }

    public boolean AddResident(Villager v) {
        if (IsFull()) {
            return false;
        } else {
            Residents.add(v);
            return true;
        }
    }

    public void RemoveResident(Villager v) {
        Residents.remove(v);
        
    }

    public boolean IsFull() {
        if (Residents.size() >= Capacity) {
            return true;
        }
        return false;
    }

    public void LevelUp() {
        super.LevelUp();
        Capacity++;
    }

    public String toString() {
        return super.toString() + ", Capacity " + Capacity;
    }

    public boolean equals(House other) {
        if (super.equals(other) && Capacity == other.Capacity) {
            return true;
        }
        return false;
    }
}