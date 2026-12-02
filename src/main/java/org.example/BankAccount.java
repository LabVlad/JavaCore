package org.example;

import java.math.BigDecimal;
import java.util.UUID;

public class BankAccount {

    private final UUID numberAccount;
    //BigDecimal лучше подходит для предметной области
    private BigDecimal amount;


    public BankAccount(BigDecimal amount) {
        this.numberAccount = UUID.randomUUID();
        this.amount = amount;
    }

    public UUID getNumberAccount() {
        return numberAccount;
    }

    public void deposit(int amount) {
        deposit(BigDecimal.valueOf(amount));
    }

    public synchronized void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("amount is null or < 0");
        depositInternal(amount);
    }

    private void depositInternal(BigDecimal amount) {
        this.amount = this.amount.add(amount);
    }


    public void withdraw(int amount) {
        withdraw(BigDecimal.valueOf(amount));
    }

    public synchronized void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("amount is null or < 0");
        if (this.amount.compareTo(amount) < 0) throw new IllegalStateException("Balance < amount");
        withdrawInternal(amount);
    }

    private void withdrawInternal(BigDecimal amount) {
        this.amount = this.amount.subtract(amount);
    }


    public synchronized BigDecimal getBalance() {
        return amount;
    }
}