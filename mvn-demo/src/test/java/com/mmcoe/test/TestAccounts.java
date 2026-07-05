package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mmcoe.pojo.BalanceException;
import com.mmcoe.pojo.Accounts;

public class TestAccounts {

    private Accounts ac;

    @BeforeEach
    public void init() {
        ac = new Accounts(1000);
    }

    @Test
    public void testGetBalance() {
        assertEquals(1000, ac.getBalance());
    }

    @Test
    public void testDeposit() {
        assertEquals(1500, ac.deposite(500));
    }

    @Test
    public void testNegativeDeposit() {
        assertThrows(IllegalArgumentException.class, () -> {
            ac.deposite(-100);
        });
    }

    @Test
    public void testWithdraw() throws BalanceException {
        assertEquals(700, ac.withdraw(300));
    }
    
    @Test
    public void testNegativeWithdraw() {
        assertThrows(IllegalArgumentException.class, () -> {
            ac.withdraw(-200);
        });
    }

    @Test
    public void testInvalidWithdraw() {
        assertThrows(BalanceException.class, () -> {
            ac.withdraw(1500);
        });
    }
}