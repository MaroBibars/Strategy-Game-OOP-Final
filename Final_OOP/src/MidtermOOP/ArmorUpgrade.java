/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class ArmorUpgrade extends Upgrade {
    public ArmorUpgrade(
            int id,
            String name,
            double price,
            int stock,
            int value,
            int requiredLevel
    ) 
    {
        super(id, name, price, stock, "DefendingUnit", value, requiredLevel);
    }

    public void Apply(Entity e) {
        DefendingUnit d = (DefendingUnit) e;
        d.Armor = d.Armor + getValue();
    }
}
