

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class AttackingUnit extends Unit implements IAttack {
    protected int AttackPower;
    protected int Range;
    
    
    public AttackingUnit(int x, int y,int health, String description, int cost, int speed, int attackPower, int range){
        super(x,y,health,description,cost,speed);
        AttackPower = attackPower;
        Range = range;
    }
    
    
    //getters
    public int getAttackPower(){
        return AttackPower;
    }
    public int getRange(){
        return Range;
    }
    
    
    public void setAttackPower(int attackPower){
        if (attackPower >= 0){
            AttackPower = attackPower;
        }
    }
    
    
    public void setRange(int range){
        if (range >= 0)
            Range = range;
    }
    
    
    protected boolean InRange(Entity target, int range){
        int dx = X - target.getX();
        int dy = Y - target.getY();
        if (dx < 0) {
            dx = -dx;
        }
        if (dy < 0) {
            dy = -dy;
        }
        return dx <= range && dy <= range;
    }
    
    public void Charge(){
        Speed = Speed * 2;
    }
    
    
    public void Attack(Entity target){
        if (!IsDestroyed() && InRange(target, Range)) {
            target.TakeDamage(AttackPower);
        }
    }
    
    public String toString(){
        return super.toString() + ", AttackPower: " + AttackPower + ", Range: " + Range;
    }
 
    
    public boolean equals(Object o){
        AttackingUnit a = (AttackingUnit) o;
        return super.equals(o) && AttackPower == a.AttackPower && Range == a.Range;
    }
    
}
