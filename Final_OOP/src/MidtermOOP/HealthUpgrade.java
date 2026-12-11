/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class HealthUpgrade extends Upgrade {
    public HealthUpgrade(
            int id,
            String name,
            double price,
            int stock,
            int value,
            int requiredLevel
    ) 
    {
        super(id, name, price, stock, "Entity", value, requiredLevel);
    }

    
    public void Apply(Entity e)
    {
        if (CanApply(e))
        {
            e.Health = e.Health + getValue();
        }
    }
}
