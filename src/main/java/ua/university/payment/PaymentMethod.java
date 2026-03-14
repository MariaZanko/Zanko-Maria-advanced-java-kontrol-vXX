package ua.university.payment;

import ua.university.exceptions.AppException;

public interface PaymentMethod {

    void pay(double amount) throws AppException;
}