package bookingAsset.paymentStrategy;

import bookingAsset.Bill;

public class CashPaymentStrategy implements  PaymentStrategy{
    @Override
    public void pay(Double amount) {
        System.out.println("Payment done using cash:"+amount);
    }
}
