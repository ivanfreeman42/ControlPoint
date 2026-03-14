package org.example;

public class User {
    private final Email email;
    private Money balance;

    public User(Email email, Money balance) {
        this.email = email;
        this.balance = balance;
    }
    public Email getEmail() {
        return email;
    }
    public Money getBalance() {
        return balance;
    }
    public void setBalance(Money balance) {
        this.balance = balance;
    }
    @Override
    public String toString() {
        return email.getEmail();
    }
}
