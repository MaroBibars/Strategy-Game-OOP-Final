/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author asus
 */
public abstract class Resource {
    private String Type;
    private int Amount;
    private int MaxAmount;

    public Resource(String type, int amount, int maxAmount) {
        Type = type;
        Amount = amount;
        MaxAmount = maxAmount;
    }

    public abstract void Collect(int amount);

    public void Use(int amount) {
        if (amount > 0) {
            Amount -= amount;
            if (Amount < 0) {
                Amount = 0;
            }
        }
    }

    public boolean IsEmpty() {
        return Amount == 0;
    }

    
    public String getType() { 
        return Type; 
    }
    
    public void setType(String type) {
        Type = type; 
    }
    
    
    public int getAmount() { 
        return Amount; 
    }
    
    
    
    public void setAmount(int amount) { 
        Amount = amount; 
    }
    
    
    public int getMaxAmount() {
        return MaxAmount;
    }
    
    
    
    
    public void setMaxAmount(int maxAmount) { 
        MaxAmount = maxAmount; 
    
    }
}
