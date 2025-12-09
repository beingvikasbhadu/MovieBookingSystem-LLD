package bookingAsset.paymentStrategy;

import bookingAsset.Bill;

public class UpiPaymentStrategy implements  PaymentStrategy{
    @Override
    public void pay(Double amount) {
        System.out.println("Payment done using cash:"+amount);
    }
}
