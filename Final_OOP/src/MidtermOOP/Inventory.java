/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class Inventory
{
    private Resource[] Resources;
    private int Capacity;
    private int Count;

    public Inventory(int capacity){
        Capacity = capacity;
        Resources = new Resource[capacity];
        Count = 0;
    }

    public void AddResource(Resource r){
        if (Count < Capacity)
        {
            Resources[Count] = r;
            Count++;
        }
    }

    public void RemoveResource(Resource r){
        for (int i = 0; i < Count; i++)
        {
            if (Resources[i] == r)
            {
                Resources[i] = Resources[Count - 1];
                Count--;
            }
        }
    }

    public Resource FindResource(String type){
        for (int i = 0; i < Count; i++)
        {
            if (Resources[i].getType().equals(type))
                return Resources[i];
        }
        return null;
    }

    public int CountResources(){
        return Count;
    }

    public int GetTotalAmount(){
        int total = 0;
        for (int i = 0; i < Count; i++)
            total = total + Resources[i].getAmount();
        return total;
    }

    public boolean HasEnough(int cost){
        return GetTotalAmount() >= cost;
    }

    
    public String toString(){
        return "Inventory: " + Count + "/" + Capacity;
    }

    
    public boolean equals(Object o){
        Inventory inv = (Inventory) o;
        return Capacity == inv.Capacity;
    }
}