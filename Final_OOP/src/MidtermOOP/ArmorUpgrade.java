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
