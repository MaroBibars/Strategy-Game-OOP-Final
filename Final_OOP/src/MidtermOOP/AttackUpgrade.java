package MidtermOOP;

/**
 *
 * @author hp
 */
public class AttackUpgrade extends Upgrade
{
    public AttackUpgrade(
            int id,
            String name,
            double price,
            int stock,
            int value,
            int requiredLevel
    )
    {
        super(id, name, price, stock, "AttackingUnit", value, requiredLevel);
    }

    public void Apply(Entity e)
    {
        if (CanApply(e) && e instanceof AttackingUnit)
        {
            AttackingUnit a = (AttackingUnit) e;
            a.AttackPower = a.AttackPower + getValue();
        }
    }
}


