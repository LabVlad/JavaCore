package org.example;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentBank {

    private final ConcurrentHashMap<UUID, BankAccount> accounts;

    public ConcurrentBank() {
        this.accounts = new ConcurrentHashMap<UUID ,BankAccount>();
    }

    public BankAccount createAccount(int sum) {
        return createAccount(BigDecimal.valueOf(sum));
    }

    public BankAccount createAccount(BigDecimal sum) {
        var newAccount = new BankAccount(sum);
        accounts.put(newAccount.getNumberAccount(), newAccount);
        return newAccount;
    }




    public void transfer(BankAccount src, BankAccount dest, int sum) {

        var srcId = src.getNumberAccount();
        var destId = dest.getNumberAccount();
        if(srcId.equals(destId)) return;

        BankAccount first;
        BankAccount second;

        if(srcId.compareTo(destId) > 0) {
            first = src;
            second = dest;
        } else {
            first = dest;
            second = src;
        }


        synchronized (first) {
            synchronized (second) {
                src.withdraw(sum);
                dest.deposit(sum);
            }
        }
    }


    public BigDecimal getTotalBalance() {
        var sum = accounts.values().stream().map(BankAccount::getBalance).reduce(BigDecimal::add);
        return sum.orElseGet(() -> BigDecimal.ZERO);
    }
}
