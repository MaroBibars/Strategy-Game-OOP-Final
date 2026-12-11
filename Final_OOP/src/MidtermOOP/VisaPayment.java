/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class VisaPayment extends Payment implements IValidate
{
    private String CardNo;
    private String CardHolder;
    private String Expiry;

    public VisaPayment(double amount, String date, String cardNo,
                       String cardHolder, String expiry)
    {
        super(amount, date);
        CardNo = cardNo;
        CardHolder = cardHolder;
        Expiry = expiry;
    }

    public String getCardNo()
    {
        return CardNo;
    }

    public String getCardHolder()
    {
        return CardHolder;
    }

    public String getExpiry()
    {
        return Expiry;
    }

    public boolean IsValid()
    {
        return CardNo.length() == 16 && CardHolder.length() > 0 && Expiry.length() > 0;
    }

    public boolean Pay()
    {
        return IsValid();
    }

    public String toString()
    {
        return "Visa Payment, Card Holder " + CardHolder + ", Card " + CardNo
               + ", Expiry " + Expiry + ", Amount " + getAmount();
    }

    public boolean equals(Object o)
    {
        VisaPayment v = (VisaPayment) o;
        return CardNo.equals(v.CardNo) && getAmount() == v.getAmount()
               && getDate().equals(v.getDate());
    }
}
