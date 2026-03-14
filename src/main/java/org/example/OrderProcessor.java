package org.example;

import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderProcessor extends OrderProcessorTemplate{
    private Logger logger = Logger.getLogger(OrderProcessor.class.getName());
    private final Payment PayPalPayment = new PayPalPayment();

    @Override
    void validateOrder() {
        System.out.println("Validating order");
    }
    @Override
    void payForOrder(User user, Order order) throws DereferencingException, PaymentException {
        try {
            PayPalPayment.payForOrder(user, order);
        }
        catch (AppException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }
        logger.info("Payment successful");
    }
    @Override
    void generateReport() {
        logger.info("Generating report");
        System.out.println("Report generated.");
    }
}
