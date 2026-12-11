package MidtermOOP;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marwanbibars
 */
public class Entity {
    protected int X;
    protected int Y;
    protected int Health;
    protected String Description;
    protected int Cost;
    
    
    public Entity(){
        X = 0;
        Y = 0;
        Health = 100;
        Description = "";
        Cost = 0;
    }
    
    public Entity(int x, int y , int health, String description, int cost){
        X = x;
        Y = y;
        Health = health;
        Description = description;
        Cost = cost;
    }
    
    
    
    // getters
    public int getX(){
        return X;
    }
    
    public int getY(){
        return Y;
    }
    
    public int getHealth(){
        return Health;
    }
    
    public String getDescription(){
        return Description;
    }
    
    public int getCost(){
        return Cost;
    }
    
    
    //setters
    public void setX(int x){
        X = x;
    }
    
    public void setY(int y){
        Y = y;
    }
    
    public void setDescription(String description){
        Description = description;
    }
    
    public void setHealth(int health){
        if (health < 0)
            Health = 0;
        else
            Health = health;
    }
    
    public void setCost(int cost){
        if (cost >= 0)
            Cost = cost;
    }
    
    
    //methods
    public void TakeDamage(int damage){
        if(damage > 0){
            Health = Health - damage;
            if (Health < 0)
                Health = 0;
        }
    }
    
    
    public boolean IsDestroyed(){
        return Health <= 0;
    }
    
    
    
    public String toString(){
        return "Description: " + Description + ", position: (" + X + ", " + Y + ")" + ", health:" + Health + ", cost: " + Cost;
    }
    
    
    public boolean equals (Object o)
    {
        Entity e = (Entity) o;
        return X == e.X && Y == e.Y && Health == e.Health && Description.equals(e.Description) && Cost == e.Cost;
    }
}
