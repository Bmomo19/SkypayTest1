package org.skypaytest.entities;

import org.skypaytest.enums.TransactionType;

import java.util.Date;

public class Transaction {
    private final Date date;
    private final int amount;
    private final TransactionType type;
    private final int balanceAfter;

    public Transaction(Date date, int amount, TransactionType type, int balanceAfter) {
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.balanceAfter = balanceAfter;
    }

    public Date getDate() {
        return date;
    }

    public int getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public int getBalanceAfter() {
        return balanceAfter;
    }
}
