/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author hp
 */
public class TradeOffer implements IValidate
{
    private String SenderName;
    private String ReceiverName;
    private String Give;
    private String Get;
    private int Amount;
    private String Status;

    public TradeOffer(String senderName, String receiverName,
                      String give, String get, int amount)
    {
        SenderName = senderName;
        ReceiverName = receiverName;
        Give = give;
        Get = get;
        Amount = amount;
        Status = "Pending";
    }

    public String getSenderName()
    {
        return SenderName;
    }

    public String getReceiverName()
    {
        return ReceiverName;
    }

    public String getGive()
    {
        return Give;
    }

    public String getGet()
    {
        return Get;
    }

    public int getAmount()
    {
        return Amount;
    }

    public String getStatus()
    {
        return Status;
    }

    public void Accept()
    {
        if (Status.equals("Pending") && IsValid())
        {
            Status = "Accepted";
        }
    }

    public void Reject()
    {
        if (Status.equals("Pending"))
        {
            Status = "Rejected";
        }
    }

    public boolean IsValid()
    {
        return SenderName.length() > 0 && ReceiverName.length() > 0
               && !SenderName.equals(ReceiverName)
               && Give.length() > 0 && Get.length() > 0 && Amount > 0;
    }

    public String toString()
    {
        return SenderName + " gives " + Amount + " " + Give + " to " + ReceiverName
               + " for " + Get + ", Status " + Status;
    }

    public boolean equals(Object o)
    {
        TradeOffer t = (TradeOffer) o;
        return SenderName.equals(t.SenderName) && ReceiverName.equals(t.ReceiverName)
               && Give.equals(t.Give) && Get.equals(t.Get) && Amount == t.Amount;
    }
}
