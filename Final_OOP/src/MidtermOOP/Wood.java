package MidtermOOP;

/**
 *
 * @author asus
 */
public class Wood extends Resource {
    private String TreeType;

    public Wood(int amount, int maxAmount, String treeType) {
        super("Wood", amount, maxAmount);
        TreeType = treeType;
    }

    @Override
    public void Collect(int amount) {
        if (amount > 0) {
            int newAmount = getAmount() + amount;
            if (newAmount > getMaxAmount()) {
                newAmount = getMaxAmount();
            }
            setAmount(newAmount);
        }
    }

    public String getTreeType() { return TreeType; }
    public void setTreeType(String treeType) { TreeType = treeType; }
}
