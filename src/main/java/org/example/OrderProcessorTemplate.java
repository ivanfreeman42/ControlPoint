package org.example;

import java.util.logging.Logger;

public abstract class OrderProcessorTemplate{
    final void process(User user, Order order, Logger logger){
        validateOrder();
        try {
            payForOrder(user, order);
        } catch (AppException e) {
            logger.severe(e.getMessage());
            e.printStackTrace();
        }
        generateReport();
    }
    abstract void payForOrder(User user, Order order) throws DereferencingException, PaymentException;
    abstract void generateReport();
    abstract void validateOrder();
}
