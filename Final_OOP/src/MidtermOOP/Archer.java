/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class Archer extends AttackingUnit{
    private int Arrows;
    private int ShootRange;
    
    public Archer(){
        super(0, 0, 80, "Archer", 60, 2, 8, 1);
        Arrows = 20;
        ShootRange = 5;
    }
    
    
    
    public Archer(int x, int y, int health, String description, int cost, int speed, int attackPower, int range, int arrows, int shootRange){
        super(x, y, health, description, cost, speed, attackPower, range);
        Arrows = arrows;
        ShootRange = shootRange;
    }
    
    //gettsers
    public int getArrows(){
        return Arrows;
    }
    
    public int getShootRange(){
        return ShootRange;
    }
    
    
    //setters 
    public void setArrows(int arrows){
        if (arrows >= 0)
            Arrows = arrows;
    }
    
    public void setShootRange(int shootRange){
        if (shootRange >=0)
            ShootRange = shootRange;
    }
    
    //methods
    
    public void Shoot(Entity target){
        if (Arrows > 0  && !IsDestroyed() && InRange(target, ShootRange)){
            target.TakeDamage(AttackPower);
            Arrows-- ;
        }
    }
    
    public void Attack(Entity target){
        if (Arrows > 0)
            Shoot(target);
        else
            super.Attack(target);
    }
    
    
    
    
    public String toString(){
        return "This is an Archer.... " + super.toString() + ", Arrows: " + Arrows
             + ", ShootRange: " + ShootRange;
    }
 
    
    public boolean equals(Object o){
        Archer a = (Archer) o;
        return super.equals(o) && Arrows == a.Arrows && ShootRange == a.ShootRange;
    }
}
