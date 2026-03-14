package org.example;

public class PayPalPayment implements Payment {
    @Override
    public void payForOrder(User client, Order order) throws DereferencingException, PaymentException {
        if(client == null){
            throw new DereferencingException("User is null");
        }
        if(order == null){
            throw new DereferencingException("Order is null");
        }
        if(order.getAmount().getAmount() < 100){
            throw new PaymentException("Amount must be greater than or equal to 100 in order:\n" + order);
        }
        else if(order.getAmount().getAmount() > client.getBalance().getAmount()){
            throw new PaymentException("Not enough money to pay for user:\n" + client + "\n" + order);
        }
        long clientBalance = client.getBalance().getAmount();
        long orderPrice = order.getAmount().getAmount();
        Money afterPayment = new Money(clientBalance - orderPrice, PossibleCurrency.DOLLAR);
        client.setBalance(afterPayment);
    }
}
