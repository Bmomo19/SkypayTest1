package org.skypaytest;

import org.junit.Before;
import org.junit.Test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.Assert.*;

public class AcceptanceTest {

    private Account account;
    private SimpleDateFormat dateFormat;

    @Before
    public void setUp() {
        account = new Account();
        dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    }

    private Date parseDate(String dateStr) throws ParseException {
        return dateFormat.parse(dateStr);
    }

    @Test
    public void testPrintStatement() throws ParseException {
        // Given
        account.deposit(1000, parseDate("10-01-2012"));
        account.deposit(2000, parseDate("13-01-2012"));
        account.withdraw(500, parseDate("14-01-2012"));

        // When
        System.out.println("\n=== Relevé bancaire généré ===");
        account.printStatement();
        System.out.println("=============================\n");

        // Then - Vérification du solde final
        assertEquals(2500, account.getBalance());
    }
}