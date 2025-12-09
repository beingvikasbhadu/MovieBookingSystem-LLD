package bookingAsset.paymentStrategy;

import bookingAsset.Bill;

public interface PaymentStrategy {
    public void pay(Double amount);
}
