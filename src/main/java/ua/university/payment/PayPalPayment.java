package ua.university.payment;

import ua.university.exceptions.AppException;

public class PayPalPayment implements PaymentMethod {
    public void pay(double amount) throws AppException {
        if (amount  <  300) {
            throw new AppException("Не менше 300 грн");
        }
        System.out.println(" через PayPal оплачено: "  + amount);
    }
}