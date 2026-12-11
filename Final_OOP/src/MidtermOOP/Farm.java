/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author kenzyelsebaie
 */
public class Farm extends Building {
    private int FoodRate;
    private int Size;

    public Farm(int X, int Y) {
        super(X, Y, 100, "Farm", 50, 3);
        this.FoodRate = 5;
        this.Size = 2;
    }

    public int getFoodRate() {
        return FoodRate;
    }

    public void setFoodRate(int FoodRate) {
        if (FoodRate > 0) {
            this.FoodRate = FoodRate;
        }
    }

    public int getSize() {
        return Size;
    }

    public void setSize(int Size) {
        if (Size > 0) {
            this.Size = Size;
        }
    }

    public int Produce() {
        int Amount = FoodRate * Size * getLevel();
        return Amount;
    }

    public void LevelUp() {
        super.LevelUp();
        FoodRate = FoodRate + 2;
        Size++;
    }

    public String toString() {
        return super.toString() + ", FoodRate " + FoodRate + ", Size " + Size;
    }

    public boolean equals(Farm other) {
        if (super.equals(other) && Size == other.Size) {
            return true;
        }
        return false;
    }
}