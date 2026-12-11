/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author asus
 */
public class Food extends Resource {
    private int SpoilTime;

    public Food(int amount, int maxAmount, int spoilTime) {
        super("Food", amount, maxAmount);
        SpoilTime = spoilTime;
    }

    @Override
    public void Collect(int amount) {
        if (amount > 0) {
            int newAmount = getAmount() + amount;
            if (newAmount > getMaxAmount()) {
                newAmount = getMaxAmount();
            }
            setAmount(newAmount);
        }
    }

    public void Spoil() {
        if (SpoilTime <= 0) {
            Use(getAmount());
        }
    }

    public int getSpoilTime() { return SpoilTime; }
    public void setSpoilTime(int spoilTime) { SpoilTime = spoilTime; }
}
