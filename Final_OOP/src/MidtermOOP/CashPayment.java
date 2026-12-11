/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class CashPayment extends Payment
{
    private int ReceiptNo;
    private double CashGiven;

    public CashPayment(double amount, String date, int receiptNo, double cashGiven)
    {
        super(amount, date);
        ReceiptNo = receiptNo;
        CashGiven = cashGiven;
    }

    public int getReceiptNo()
    {
        return ReceiptNo;
    }

    public double getCashGiven()
    {
        return CashGiven;
    }

    public double CalcChange()
    {
        return CashGiven - getAmount();
    }

    public boolean Pay()
    {
        return CashGiven >= getAmount();
    }

    public String toString()
    {
        return "Cash Payment, Receipt " + ReceiptNo + ", Amount " + getAmount()
               + ", Cash Given " + CashGiven + ", Change " + CalcChange();
    }

    public boolean equals(Object o)
    {
        CashPayment c = (CashPayment) o;
        return ReceiptNo == c.ReceiptNo && getAmount() == c.getAmount()
               && getDate().equals(c.getDate());
    }
}
