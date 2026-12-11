/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class DefendingUnit extends Unit implements IAttack {
    protected int Armor;
    private String GuardPost;
 
    public DefendingUnit()
    {
        super(0, 0, 150, "Defender", 80, 1);
        Armor = 5;
        GuardPost = "Gate";
    }
 
    public DefendingUnit(int x, int y, int health, String description, int cost, int speed,
                         int armor, String guardPost){
        super(x, y, health, description, cost, speed);
        Armor = armor;
        GuardPost = guardPost;
    }
 
    
    public DefendingUnit(int Armor, String GuardPost) {
        this.Armor = Armor;
        this.GuardPost = GuardPost;
    }

    //getters 
    public int getArmor() {
        return Armor; }
    
    public String getGuardPost() {
        return GuardPost; }
    
    
    public void setGuardPost(String guardPost) { 
        GuardPost = guardPost; }
 
    public int getAttackPower(){
        return Armor / 2;
    }
 
    
    //setters
    public void setArmor(int armor){
        if (armor >= 0)
            Armor = armor;
    }
 
  
    
   //methods

    
    public void Guard(){
        Stop();
    }
 
    public void Attack(Entity target){
        if (!IsDestroyed())
            target.TakeDamage(getAttackPower());
    }
    
    
    
    public void TakeDamage(int damage){
        int realDamage = damage - Armor;
        if (realDamage < 1)
            realDamage = 1;
        super.TakeDamage(realDamage);
    }
 
    
    public String toString(){
        return "DefendingUnit -> " + super.toString() + ", Armor: " + Armor
             + ", GuardPost: " + GuardPost;
    }
    
 
    public boolean equals(Object o){
        DefendingUnit d = (DefendingUnit) o;
        return super.equals(o) && Armor == d.Armor && GuardPost.equals(d.GuardPost);
    }
}

