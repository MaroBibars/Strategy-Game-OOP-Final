/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public abstract class Payment
{
    private double Amount;
    private String Date;

    public Payment(double amount, String date)
    {
        Amount = amount;
        Date = date;
    }

    public double getAmount()
    {
        return Amount;
    }

    public void setAmount(double amount)
    {
        Amount = amount;
    }

    public String getDate()
    {
        return Date;
    }

    public abstract boolean Pay();

    public String toString()
    {
        return "Payment of " + Amount + " on " + Date;
    }

    public boolean equals(Object o)
    {
        Payment p = (Payment) o;
        return Amount == p.Amount && Date.equals(p.Date);
    }
}

