/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author asus
 */
public class Stone extends Resource {
    private int Hardness;

    public Stone(int amount, int maxAmount, int hardness) {
        super("Stone", amount, maxAmount);
        Hardness = hardness;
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

    public int getHardness() { return Hardness; }
    public void setHardness(int hardness) { Hardness = hardness; }
}
