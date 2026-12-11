/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class UnitGroup implements IMove, IAttack {
    private String Name;
    private Unit[] Units;
    private int MaxUnits;
    private int NumUnits;
    
    
    public UnitGroup(){
        Name = "Group";
        MaxUnits = 10;
        Units = new Unit[MaxUnits];
        NumUnits = 0;
    }
    
    public UnitGroup(String name, int maxUnits){
        Name = name;
        MaxUnits = maxUnits;
        Units = new Unit[maxUnits];
        NumUnits = 0 ;
    }
    
    
    //getters
    public String getName(){
        return Name;
    }
    
    public int getMaxUnits(){
        return MaxUnits;
    }
    
    //setters
    public void setName(String name){
        Name = name;
    }
    
   
    
    public boolean AddUnit(Unit unit){
        if(IsFull())
            return false;
        else
            Units[NumUnits] = unit;
        NumUnits++;
        return true;
    }
    
    public boolean RemoveUnit(Unit unit){
        int i = IndexOf(unit);
        if (i == -1)
            return false;
        for (int j = i ; j < NumUnits -1 ; j++){
            Units[j] = Units[j+ 1];
        }
        Units[NumUnits - 1] = null;
        NumUnits--;
        return true;
    }
    
    
    public int IndexOf(Unit unit){
        boolean found = false;
        int i = 0;
        while (!found && i < NumUnits){
            found = (Units[i] == unit);
            i++;
        }
        if (found)
            return i - 1;
        else 
            return -1;
    }
    
    public Unit findUnit(int id){
        if (id >= 0 && id<NumUnits)
            return Units[id];
        return null;
    }
    
    
    public int CountUnits(){
        return NumUnits;
    }
    
    
    public int GetTotalAttack(){
        int total = 0;
        for (int i = 0; i < NumUnits; i++){
            total = total + Units[i].getAttackPower();
        }
        return total;
    }

    public boolean IsFull(){
        return NumUnits == MaxUnits;
    }
    
    
    public void Move(Entity target){
        for (int i = 0 ; i < NumUnits ; i++)
            Units[i].Move(target);
    }
    
    public void Move(int x, int y){
        for (int i = 0; i < NumUnits ; i++)
            Units[i].Move(x,y);
    }
    
    public void Stop(){
        for ( int i = 0 ; i < NumUnits ; i++){
            Units[i].Stop();
        }
    }
    
    
    
    public void Attack(Entity target){
        for( int i = 0 ; i < NumUnits ; i ++ ){
            if (Units[i].getAttackPower() > 0 ){
                IAttack attacker = (IAttack) Units[i];
                attacker.Attack(target);
            }
        }
    }
       
    public String toString()
    {
        String s = "UnitGroup: " + Name + ", Units: " + NumUnits + "/" + MaxUnits;
        return s;
    }
 
    public boolean equals(Object o)
    {
        UnitGroup g = (UnitGroup) o;
        return Name.equals(g.Name) && MaxUnits == g.MaxUnits && NumUnits == g.NumUnits;
    }    
    
    
}
