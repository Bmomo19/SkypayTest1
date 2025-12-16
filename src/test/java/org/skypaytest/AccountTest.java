package org.skypaytest;

import org.junit.Test;
import static org.junit.Assert.*;

public class AccountTest {
    @Test
    public void testDepositIncreasesBalance() {
        Account account = new Account();
        account.deposit(1000);
        assertEquals(1000, account.getBalance());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDepositNegativeAmountThrowsException() {
        Account account = new Account();
        account.deposit(-100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDepositZeroThrowsException() {
        Account account = new Account();
        account.deposit(0);
    }

    @Test
    public void testWithdrawDecreasesBalance() {
        Account account = new Account();
        account.deposit(1000);
        account.withdraw(500);
        assertEquals(500, account.getBalance());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWithdrawMoreThanBalanceThrowsException() {
        Account account = new Account();
        account.deposit(1000);
        account.withdraw(1500);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWithdrawNegativeAmountThrowsException() {
        Account account = new Account();
        account.withdraw(-100);
    }

    @Test
    public void testMultipleTransactions() {
        Account account = new Account();
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);
        assertEquals(2500, account.getBalance());
    }

    @Test
    public void testPrintStatementDoesNotThrowException() {
        Account account = new Account();
        account.deposit(1000);
        account.withdraw(500);
        // Vérifier que printStatement ne lance pas d'exception
        try {
            account.printStatement();
            // Si on arrive ici, aucune exception n'a été levée
            assertTrue(true);
        } catch (Exception e) {
            fail("printStatement() ne devrait pas lancer d'exception");
        }
    }
}
