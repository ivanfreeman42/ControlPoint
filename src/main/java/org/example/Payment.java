package org.example;

public interface Payment {
    void payForOrder(User client, Order order) throws DereferencingException, PaymentException;
}
