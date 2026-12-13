
package com.example.maven_atm;




import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ATMTest {

    private ATM atm;

    @BeforeEach
    public void setUp() {
        atm = new ATM("1234567890", 1234, 5000.0);
    }

    // Test Case 1: Valid login
    @Test
    public void testValidLogin() {
        assertTrue(atm.login("1234567890", 1234));
    }

    // Test Case 2: Incorrect PIN
    @Test
    public void testInvalidLogin() {
        assertFalse(atm.login("1234567890", 9999));
    }

    // Test Case 3: Check balance
    @Test
    public void testCheckBalance() {
        assertEquals(5000.0, atm.checkBalance());
    }

    // Test Case 4: Valid withdrawal
    @Test
    public void testWithdraw() {
        assertEquals(
            "Amount withdrawn successfully",
            atm.withdraw(1000.0)
        );

        assertEquals(4000.0, atm.checkBalance());
    }

    // Test Case 5: Insufficient balance
    @Test
    public void testInsufficientBalance() {
        assertEquals(
            "Insufficient balance",
            atm.withdraw(6000.0)
        );

        assertEquals(5000.0, atm.checkBalance());
    }

    // Test Case 6: Valid deposit
    @Test
    public void testDeposit() {
        assertEquals(
            "Balance updated successfully",
            atm.deposit(2000.0)
        );

        assertEquals(7000.0, atm.checkBalance());
    }

    // Test Case 7: Negative deposit
    @Test
    public void testNegativeDeposit() {
        assertEquals(
            "Invalid amount",
            atm.deposit(-500.0)
        );

        assertEquals(5000.0, atm.checkBalance());
    }

    // Test Case 8: Change ATM PIN
    @Test
    public void testChangePin() {
        assertTrue(atm.changePin(1234, 5678));

        assertTrue(atm.login("1234567890", 5678));
    }
}
