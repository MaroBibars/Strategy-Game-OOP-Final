package MidtermOOP;

/**
 *
 * @author hp
 */
public class Voucher implements IValidate
{
    private String Code;
    private double Discount;
    private String Expiry;
    private boolean Used;

    public Voucher(String code, double discount, String expiry)
    {
        Code = code;
        Discount = discount;
        Expiry = expiry;
        Used = false;
    }

    public String getCode()
    {
        return Code;
    }

    public double getDiscount()
    {
        return Discount;
    }

    public String getExpiry()
    {
        return Expiry;
    }

    public boolean getUsed()
    {
        return Used;
    }

    public boolean IsValid()
    {
        return !Used && Discount > 0 && Discount <= 100;
    }

    public void MarkUsed()
    {
        Used = true;
    }

    public String toString()
    {
        return "Voucher " + Code + ", Discount " + Discount + "%, Expiry " + Expiry
               + ", Used " + Used;
    }

    public boolean equals(Object o)
    {
        Voucher v = (Voucher) o;
        return Code.equals(v.Code);
    }
}