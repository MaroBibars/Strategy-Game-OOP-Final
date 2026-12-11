/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class SpeedUpgrade extends Upgrade {
    public SpeedUpgrade(
            int id,
            String name,
            double price,
            int stock,
            int value,
            int requiredLevel
    )
    {
        super(id, name, price, stock, "Unit", value, requiredLevel);
    }

    public void Apply(Entity e)
{
    if (CanApply(e) && e instanceof Unit)
    {
        Unit u = (Unit) e;
        u.Speed = u.Speed + getValue();
    }
}
}
