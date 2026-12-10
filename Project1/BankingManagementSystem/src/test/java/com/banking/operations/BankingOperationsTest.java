package com.banking.operations;

import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import org.junit.jupiter.api.*;
import java.sql.Connection;
import java.sql.Statement;
import static org.junit.jupiter.api.Assertions.*;

class BankingOperationsTest {

    private static BankingOperations ops;
    private static DBConnection db;

    @BeforeAll
    static void setUp() {
        db = new DBConnection();
        ops = new BankingOperations(db);
    }

    @BeforeEach
    void clean() throws Exception {
        try (Connection c = db.getConnection(); Statement s = c.createStatement()) {
            s.execute("SET FOREIGN_KEY_CHECKS=0");
            s.execute("TRUNCATE transactions");
            s.execute("TRUNCATE accounts");
            s.execute("TRUNCATE customers");
            s.execute("SET FOREIGN_KEY_CHECKS=1");
        }
    }
    
    @Test
    void createCustomer_returnsId() throws Exception {
        int id = ops.createCustomer("Alice", "alice@test.com", "555-0001");
        assertTrue(id > 0);
    }
    
    @Test
    void createCustomer_duplicateEmail_throws() throws Exception {
        ops.createCustomer("Alice", "alice@test.com", "555-0001");
        assertThrows(Exception.class, () ->
            ops.createCustomer("Bob", "alice@test.com", "555-0002"));
    }
    
    
    @Test
    void createAccount_unknownCustomer_throws() {
        assertThrows(InvalidAccountException.class, () ->
            ops.createAccount(9999, "Savings"));
    }
    
    @Test
    void createAccount_badType_throws() throws Exception {
        int id = ops.createCustomer("Alice", "a@t.com", "555");
        assertThrows(InvalidAccountException.class, () ->
            ops.createAccount(id, "Checking"));
    }
    
    @Test
    void deposit_increasesBalance() throws Exception {
        int id = ops.createCustomer("Alice", "a@t.com", "555");
        long acc = ops.createAccount(id, "Savings");
        ops.deposit(acc, 500.0);
        assertEquals(500.0, ops.checkBalance(acc), 0.001);
    }
    
    @Test
    void withdraw_insufficient_throwsAndBalanceUnchanged() throws Exception {
        int id = ops.createCustomer("Alice", "a@t.com", "555");
        long acc = ops.createAccount(id, "Savings");
        ops.deposit(acc, 100.0);
        assertThrows(InsufficientBalanceException.class, () -> ops.withdraw(acc, 500.0));
        assertEquals(100.0, ops.checkBalance(acc), 0.001);   
    }
    
    @Test
    void transfer_movesMoney() throws Exception {
        int id = ops.createCustomer("Alice", "a@t.com", "555");
        long from = ops.createAccount(id, "Savings");
        long to = ops.createAccount(id, "Current");
        ops.deposit(from, 1000.0);
        ops.transfer(from, to, 300.0);
        assertEquals(700.0, ops.checkBalance(from), 0.001);
        assertEquals(300.0, ops.checkBalance(to), 0.001);
    }
    
    @Test
    void transfer_sameAccount_throws() throws Exception {
        int id = ops.createCustomer("Alice", "a@t.com", "555");
        long acc = ops.createAccount(id, "Savings");
        ops.deposit(acc, 500.0);
        assertThrows(IllegalArgumentException.class, () -> ops.transfer(acc, acc, 100.0));
        assertEquals(500.0, ops.checkBalance(acc), 0.001);
    }
    
    @Test
    void transfer_unknownReceiver_rollsBack() throws Exception {
        int id = ops.createCustomer("Alice", "a@t.com", "555");
        long from = ops.createAccount(id, "Savings");
        ops.deposit(from, 500.0);
        assertThrows(InvalidAccountException.class, () -> ops.transfer(from, 9999L, 100.0));
        assertEquals(500.0, ops.checkBalance(from), 0.001);   // ← the critical assertion
    }
}