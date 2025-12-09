package bookingAsset;

import bookingAsset.paymentStrategy.PaymentStrategy;
import customDataType.BillStatus;

public class Bill {
    Double amount;
    BillStatus billStatus=BillStatus.PENDING;
    PaymentStrategy paymentStrategy;
    Ticket ticket;

    public Bill(Double amount,Ticket ticket) {
        this.amount = amount;
        this.ticket=ticket;
    }

    public void payBill(PaymentStrategy paymentStrategy)
    {
        if(billStatus==BillStatus.PAID)
        {
            System.out.println("Bill is already paid");
            return;
        }
        paymentStrategy.pay(amount);
        billStatus=BillStatus.PAID;
    }

    public Double getAmount() {
        return amount;
    }

    public BillStatus getBillStatus() {
        return billStatus;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public Ticket getTicket()
    {
        if(billStatus==BillStatus.PAID)
        return ticket;
        else
            return null;
    }
    @Override
    public String toString() {
        return "Bill{" +
                "amount=" + amount +
                ", billStatus=" + billStatus +
                ", paymentStrategy=" + paymentStrategy +
                '}';
    }
}
