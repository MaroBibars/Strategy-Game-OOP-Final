/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public abstract class Upgrade
{
    private int Id;
    private String Name;
    private double Price;
    private int Stock;
    private int Sold;
    private String TargetType;
    private int Value;
    private int RequiredLevel;

    public Upgrade(int id, String name, double price, int stock,
                   String targetType, int value, int requiredLevel)
    {
        Id = id;
        Name = name;
        Price = price;
        Stock = stock;
        Sold = 0;
        TargetType = targetType;
        Value = value;
        RequiredLevel = requiredLevel;
    }

    public int getId()
    {
        return Id;
    }

    public String getName()
    {
        return Name;
    }

    public double getPrice()
    {
        return Price;
    }

    public int getStock()
    {
        return Stock;
    }

    public int getSold()
    {
        return Sold;
    }

    public String getTargetType()
    {
        return TargetType;
    }

    public int getValue()
    {
        return Value;
    }

    public int getRequiredLevel()
    {
        return RequiredLevel;
    }

    public boolean IsAvailable()
    {
        return Stock > 0;
    }

    public void DecreaseStock()
    {
        if (Stock > 0)
        {
            Stock--;
            Sold++;
        }
    }

    public boolean CanApply(Entity e)
    {
        if (e == null)
        {
            return false;
        }
        return !e.IsDestroyed();
    }

    public abstract void Apply(Entity e);

    public String toString()
    {
        return "Upgrade " + Id + ", " + Name + ", Price " + Price + ", Stock " + Stock
               + ", Sold " + Sold + ", Target " + TargetType + ", Value " + Value
               + ", Level " + RequiredLevel;
    }

    public boolean equals(Object o)
    {
        Upgrade u = (Upgrade) o;
        return Id == u.Id && Name.equals(u.Name);
    }
}

