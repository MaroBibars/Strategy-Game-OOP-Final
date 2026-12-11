/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class Voucher implements IValidate
{
    private String Code;
    private double Discount;   // percentage from 1 to 100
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