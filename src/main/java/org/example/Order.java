package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<OrderItem> itemList;
    private Money amount;
    private Email clientEmail;
    private String orderId;
    public Order(){
        this.itemList = new ArrayList<>();
        this.amount = null;
        this.clientEmail = null;
        this.orderId = null;
    }
    public Order(List<OrderItem> itemList, Money amount, Email clientEmail, String orderId){
        this.itemList = itemList;
        this.amount = amount;
        this.clientEmail = clientEmail;
        this.orderId = orderId;
    }
    public Email getClientEmail(){
        return clientEmail;
    }
    public Money getAmount(){
        return amount;
    }
    public String getOrderId(){
        return orderId;
    }
    public void addItem(OrderItem item){
        itemList.add(item);
    }
   @Override
    public String toString() {
        return "Order id: " + orderId;
   }
}
