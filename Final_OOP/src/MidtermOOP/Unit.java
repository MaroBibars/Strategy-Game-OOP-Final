package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class Unit extends Entity implements IMove, IUpgradable {
    protected int Speed;
    protected boolean Moving;
    
    public Unit()
    {
        super();
        Speed = 1;
        Moving = false;
    }
    
    
    public Unit(int x, int y, int health, String description, int cost, int speed){
        super(x,y,health,description,cost);
        Speed = speed;
        Moving = false;
    }
    
    public int getAttackPower(){
        return 0;
    }
    
    public int getSpeed(){
        return Speed;
    }
   
    public void setSpeed(int speed){
        if (speed >= 0)
            Speed = speed;
    }
    
    public boolean isMoving(){
        return Moving;
    }
    
    
    public void Move(int x, int y){
        if (Speed > 0 && !IsDestroyed()){
            Moving = true;
            X = x;
            Y = y;
        }
    }
    
    
    public void Move(Entity target){
        Move(target.getX(),target.getY());
        
    }
    
    public void Stop(){
        Moving = false;
    }
    
    
    public void ApplyUpgrade(Upgrade upgrade){
        if (upgrade.CanApply(this))
            upgrade.Apply(this);
    }
    
    
    public String toString(){
        return super.toString() + ", speed: " + Speed;
    }
    
    
    public boolean equals(Object o){
        Unit u = (Unit) o;
        return super.equals(o) && Speed == u.Speed;
    }
}
