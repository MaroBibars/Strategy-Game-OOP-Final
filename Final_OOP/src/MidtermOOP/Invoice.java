/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
import java.util.ArrayList;

public class Invoice
{
    private int InvoiceNo;
    private String BuyerName;
    private ArrayList<Upgrade> Upgrades;
    private double Total;
    private String Date;

    public Invoice(int invoiceNo, String buyerName, String date)
    {
        InvoiceNo = invoiceNo;
        BuyerName = buyerName;
        Date = date;
        Upgrades = new ArrayList<Upgrade>();
        Total = 0;
    }

    public int getInvoiceNo()
    {
        return InvoiceNo;
    }

    public String getBuyerName()
    {
        return BuyerName;
    }

    public double getTotal()
    {
        return Total;
    }

    public String getDate()
    {
        return Date;
    }

    public void AddUpgrade(Upgrade u)
    {
        if (u.IsAvailable())
        {
            Upgrades.add(u);
            CalcTotal();
        }
    }

    public void RemoveUpgrade(Upgrade u)
    {
        Upgrades.remove(u);
        CalcTotal();
    }

    public Upgrade FindUpgrade(int Id)
    {
        for (int i = 0; i < Upgrades.size(); i++)
        {
            if (Upgrades.get(i).getId() == Id)
            {
                return Upgrades.get(i);
            }
        }
        return null;
    }

    public int CountUpgrades()
    {
        return Upgrades.size();
    }

    public double CalcTotal()
    {
        double sum = 0;
        for (int i = 0; i < Upgrades.size(); i++)
        {
            sum = sum + Upgrades.get(i).getPrice();
        }
        Total = sum;
        return Total;
    }

   
    public boolean ApplyVoucher(Voucher v)
    {
        if (v.IsValid())
        {
            Total = Total - (Total * v.getDiscount() / 100);
            v.MarkUsed();
            return true;
        }
        return false;
    }

    public boolean Pay(Payment p)
    {
        p.setAmount(Total);
        if (Upgrades.size() > 0 && p.Pay())
        {
            for (int i = 0; i < Upgrades.size(); i++)
            {
                Upgrades.get(i).DecreaseStock();
            }
            return true;
        }
        return false;
    }

    public String toString()
    {
        return "Invoice " + InvoiceNo + ", Buyer " + BuyerName + ", Date " + Date
               + ", Upgrades " + Upgrades.size() + ", Total " + Total;
    }

    public boolean equals(Object o)
    {
        Invoice i = (Invoice) o;
        return InvoiceNo == i.InvoiceNo;
    }
}
