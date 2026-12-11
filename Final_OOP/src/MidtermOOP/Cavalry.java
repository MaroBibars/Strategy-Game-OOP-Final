/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class Cavalry extends AttackingUnit {
    private int HorseSpeed;
    private int ChargeBonus;
    
    
    public Cavalry(){
        super(0, 0, 120, "Cavalry", 100, 3, 12, 1);
        HorseSpeed = 4;
        ChargeBonus = 5;
    }
    
    public Cavalry(int x , int y, int health, String description, int cost, int speed, int attackPower, int range, int horseSpeed, int chargeBonus){
        super(x, y, health, description, cost, speed, attackPower, range);
        HorseSpeed = horseSpeed;
        ChargeBonus = chargeBonus;
    }
    
    //getters
    public int getHorseSpeed(){
        return HorseSpeed;
    }
    
    public int getChargeBonus(){
        return ChargeBonus;
    }
    
    
    //setters
    public void setHorseSpeed(int horseSpeed){
        if (horseSpeed >= 0)
            HorseSpeed = horseSpeed;
    }
    
    public void setChargeBonus(int chargeBonus){
        if (chargeBonus >= 0)
            ChargeBonus = chargeBonus;
    }
    
    
    
    public void Charge(){
        Speed = Speed + HorseSpeed;
        AttackPower = AttackPower + ChargeBonus;
    }
    
    
    
    
    
    public void Attack(Entity target){
        if(!IsDestroyed()){
            Move(target);
            target.TakeDamage(AttackPower);
            Stop();
        }
    }
    
    
    public String toString(){
        return "This is a Cavalry..... " + super.toString() + ", horseSpeed: " + HorseSpeed + ", ChargeBonus: " + ChargeBonus;
    }
    
    
    public boolean equals(Object o){
        Cavalry c = (Cavalry) o;
        return super.equals(o) && HorseSpeed == c.HorseSpeed && ChargeBonus == c.ChargeBonus;
    }
}
