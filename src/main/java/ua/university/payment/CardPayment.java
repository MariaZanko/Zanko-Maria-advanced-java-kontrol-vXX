package ua.university.payment;

import ua.university.exceptions.AppException;

public class CardPayment implements PaymentMethod {
    public void pay(double amount) throws AppException {
        if (amount  >  30000) {
            throw new AppException("Ліміт 30к");
        }
        System.out.println("Карткою оплачено: " + amount);
    }
}