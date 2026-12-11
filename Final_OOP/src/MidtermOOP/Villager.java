/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class Villager extends Unit{
    public static final int GATHER_AMOUNT = 10;
    private int Carrying;
    
    
    public Villager(){
        super(0,0,50,"Villager",50,2);
        Carrying = 0;
    }
    
    
    public Villager(int x, int y, int health, String description, int cost, int speed, int carrying){
        super(x,y,health,description,cost,speed);
        Carrying = carrying;
    }
    
    //getter
    public int getCarrying(){
        return Carrying;
    }
    
    //setter
    
    public void setCarrying(int carrying){
        if (carrying >= 0)
            Carrying = carrying;
    }
    
    
    //method
    public void Gather(Resource resource){
        if(!resource.IsEmpty())
        {
            int amount = GATHER_AMOUNT;
            if (resource.getAmount() < amount)
                amount = resource.getAmount();
            resource.Use(amount);
            Carrying = Carrying + amount;
        }
    }
    
    public void Build(Building building){
        Move(building);
        building.Repair();
        Stop();
    }
  
    
    public String toString()
    {
        return "This is a Villager....  " + super.toString() + ", Carrying: " + Carrying;
    }
 
    public boolean equals(Object o)
    {
        Villager v = (Villager) o;
        return super.equals(o) && Carrying == v.Carrying;
    }
}
