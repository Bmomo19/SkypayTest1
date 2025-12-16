package org.skypaytest;

import org.skypaytest.entities.Transaction;
import org.skypaytest.enums.TransactionType;
import org.skypaytest.services.AccountService;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Account implements AccountService {
    private int balance;
    private ArrayList<Transaction> transactions;

    public Account() {
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    @Override
    public void deposit(int amount) {
        // Validation
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du depot doit être positif.");
        }

        // Update du solde
        balance += amount;

        // Enregistrement de la transaction
        transactions.add(new Transaction(
                new Date(),
                amount,
                TransactionType.DEPOSIT,
                balance
        ));
    }

    @Override
    public void withdraw(int amount) {
        // Validations
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Solde insuffisant pour effectuer ce retrait");
        }

        // update du solde
        balance -= amount;

        // Enregistrement de la transaction
        transactions.add(new Transaction(
                new Date(),
                amount,
                TransactionType.WITHDRAWAL,
                balance
        ));
    }

    @Override
    public void printStatement() {
        System.out.println("Date       | Amount | Balance");
        System.out.println("--------------------------------");

        // Affichage du plus récent au plus ancien
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String dateStr = sdf.format(t.getDate());
            String amountStr = t.getType() == TransactionType.DEPOSIT
                    ? String.format("%d", t.getAmount())
                    : String.format("-%d", t.getAmount());
            System.out.printf("%s | %s | %d%n",
                    dateStr, amountStr, t.getBalanceAfter());
        }
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount, Date date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif");
        }
        balance += amount;
        transactions.add(new Transaction(date, amount, TransactionType.DEPOSIT, balance));
    }

    public void withdraw(int amount, Date date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Solde insuffisant");
        }
        balance -= amount;
        transactions.add(new Transaction(date, amount, TransactionType.WITHDRAWAL, balance));
    }
}
