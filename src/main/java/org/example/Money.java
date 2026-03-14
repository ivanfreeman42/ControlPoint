package org.example;

public class Money {
    private final long amount;
    private final PossibleCurrency currency;
    public Money(long amount, PossibleCurrency currency) {
        this.amount = amount;
        this.currency = currency;
    }
    public long getAmount() {
        return amount;
    }
    public PossibleCurrency getCurrency() {
        return currency;
    }
    @Override
    public boolean equals(Object o) {
        return o instanceof Money
                && amount == ((Money)o).amount
                && currency == ((Money)o).currency;
    }
}
