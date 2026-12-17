package com.banking.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.sql.SQLIntegrityConstraintViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.utility.AccountNumberGenerator;
import com.banking.model.Customer;
import com.banking.model.Transaction;


public class BankingOperations implements BankOperations {

    private static final Logger LOG = LoggerFactory.getLogger(BankingOperations.class);
    private static final int MAX_ACCOUNT_NUMBER_ATTEMPTS = 5;
    private final DBConnection db;

    public BankingOperations() {
        this.db = new DBConnection();
    }

    /** Constructor injection lets tests supply a different DBConnection. */
    public BankingOperations(DBConnection db) {
        this.db = db;
    }

    /**
     * Creates a customer if the email is not already registered.
     * Returns the generated customer_id, or throws SQLException on duplicate email / DB failure.
     */
    @Override
    public int createCustomer(String name, String email, String phone) throws SQLException {
        LOG.info("createCustomer: start, email={}", email);

        // Reject duplicate email before attempting the insert.
        String checkSql = "SELECT 1 FROM customers WHERE email = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement check = conn.prepareStatement(checkSql);
        ) {
            check.setString(1, email);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    LOG.warn("createCustomer: duplicate email rejected, email={}", email);
                    throw new SQLException("Email already registered: " + email);
                }
            }
        } catch (SQLException e) {
            LOG.error("createCustomer: failed during duplicate-email check, email={}", email, e);
            throw e;
        }
        int customerID = -1;
        Customer customer = new Customer(customerID, name, email, phone);

        // Insert and return the auto-generated customer_id.
        String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    LOG.info("createCustomer: success, customerId={}, email={}", id, email);
                    return id;
                }
            }
        } catch (SQLException e) {
            LOG.error("createCustomer: insert failed, email={}", email, e);
            throw e;
        }
        LOG.warn("createCustomer: insert executed but no generated key returned, email={}", email);
        return -1;
    }

    /**
     * Creates a bank account for an existing customer with balance 0.00.
     * Account type must be Savings or Current; the customer must already exist.
     * Returns the DB-assigned account_number.
     */
    @Override
    public long createAccount(int customerId, String accountType) throws SQLException, InvalidAccountException {
        LOG.info("createAccount: start, customerId={}, accountType={}", customerId, accountType);

        if (!"Savings".equalsIgnoreCase(accountType) && !"Current".equalsIgnoreCase(accountType)) {
            LOG.warn("createAccount: invalid account type '{}' for customerId={}", accountType, customerId);
            throw new InvalidAccountException("Account type must be Savings or Current.");
        }

        // Ensure the customer exists before creating an account for them.
        String checkSql = "SELECT 1 FROM customers WHERE customer_id = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement check = conn.prepareStatement(checkSql);
        ) {
            check.setInt(1, customerId);
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    LOG.warn("createAccount: customer not found, customerId={}", customerId);
                    throw new InvalidAccountException("No customer with ID " + customerId);
                }
            }
        } catch (SQLException e) {
            LOG.error("createAccount: customer lookup failed, customerId={}", customerId, e);
            throw e;
        }

        // Insert the app-generated account number explicitly, retrying on the (astronomically rare)
        // PRIMARY KEY collision. Uniqueness is enforced by the DB constraint — no SELECT pre-check.
        String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, created_date) "
                   + "VALUES (?, ?, ?, 0.00, ?)";

        for (int attempt = 1; attempt <= MAX_ACCOUNT_NUMBER_ATTEMPTS; attempt++) {
            long accountNumber = AccountNumberGenerator.generateAccountNumber();
            try (Connection conn = db.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setLong(1, accountNumber);
                ps.setInt(2, customerId);
                ps.setString(3, accountType);
                ps.setDate(4, java.sql.Date.valueOf(java.time.LocalDate.now()));
                ps.executeUpdate();

                LOG.info("createAccount: success, customerId={}, accountNumber={}", customerId, accountNumber);
                return accountNumber;

            } catch (SQLIntegrityConstraintViolationException dup) {
                LOG.warn("createAccount: accountNumber collision on attempt {} (number={}), retrying",
                        attempt, accountNumber);
                // loop and retry with a fresh generated number
            }
        }
        throw new SQLException("Could not generate a unique account number after "
                + MAX_ACCOUNT_NUMBER_ATTEMPTS + " attempts");
    }

    /**
     * Prints the customer's profile and the list of accounts belonging to them.
     */
    @Override
    public void viewCustomerDetails(int customerId) throws SQLException, InvalidAccountException {
        LOG.info("viewCustomerDetails: start, customerId={}", customerId);

        // Customer profile.
        String customerSql = "SELECT customer_id, customer_name, email, phone FROM customers WHERE customer_id = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(customerSql);
        ) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    LOG.warn("viewCustomerDetails: customer not found, customerId={}", customerId);
                    throw new InvalidAccountException("No customer with ID " + customerId);
                }
                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Name:        " + rs.getString("customer_name"));
                System.out.println("Email:       " + rs.getString("email"));
                System.out.println("Phone:       " + rs.getString("phone"));
            }
        } catch (SQLException e) {
            LOG.error("viewCustomerDetails: customer lookup failed, customerId={}", customerId, e);
            throw e;
        }

        // Accounts belonging to the customer.
        String accountsSql = "SELECT account_number, account_type, balance, created_date FROM accounts WHERE customer_id = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(accountsSql);
        ) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nAccounts\n============================:");
                boolean any = false;
                if (!rs.next()) {
                    LOG.info("viewCustomerDetails: customer has no accounts, customerId={}", customerId);
                    System.out.println("No accounts.");
                    return;
                }
                while (rs.next()) {
                    any = true;
                    System.out.println("Account Number: " + rs.getLong("account_number"));
                    System.out.println("Account Type: " + rs.getString("account_type"));
                    System.out.println("Account Balance: " + rs.getDouble("balance"));
                    System.out.println("Date Opened: " + rs.getDate("created_date"));
                    System.out.println();

                if (!any) System.out.println("  (none)");
            }
        } catch (SQLException e) {
            LOG.error("viewCustomerDetails: accounts lookup failed, customerId={}", customerId, e);
            throw e;
        }
        }

        LOG.info("viewCustomerDetails: complete, customerId={}", customerId);
    }

    /**
     * Returns the current balance for the given account, or throws InvalidAccountException if it does not exist.
     */
    @Override
    public double checkBalance(long accountNumber) throws SQLException, InvalidAccountException {
        LOG.debug("checkBalance: start, accountNumber={}", accountNumber);
        String sql = "SELECT balance FROM accounts WHERE account_number = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setLong(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double balance = rs.getDouble("balance");
                    LOG.info("checkBalance: accountNumber={}, balance={}", accountNumber, balance);
                    return balance;
                }
            }
        } catch (SQLException e) {
            LOG.error("checkBalance: query failed, accountNumber={}", accountNumber, e);
            throw e;
        }
        LOG.warn("checkBalance: account not found, accountNumber={}", accountNumber);
        throw new InvalidAccountException("No account with number " + accountNumber);
    }

    /**
     * Credits the account balance and records a DEPOSIT transaction row.
     * Rejects non-positive amounts.
     */
    @Override
    public void deposit(long accountNumber, double amount) throws SQLException, InvalidAccountException {
        LOG.info("deposit: start, accountNumber={}, amount={}", accountNumber, amount);
        if (amount <= 0) {
            LOG.warn("deposit: rejected non-positive amount={} for accountNumber={}", amount, accountNumber);
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setDouble(1, amount);
            ps.setLong(2, accountNumber);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                LOG.warn("deposit: account not found, accountNumber={}", accountNumber);
                throw new InvalidAccountException("No account with number " + accountNumber);
            }
        } catch (SQLException e) {
            LOG.error("deposit: balance update failed, accountNumber={}, amount={}",
                    accountNumber, amount, e);
            throw e;
        }

        // Transaction row is inserted on a separate connection (see known limitation: not atomic with the update above).
        String txnSql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, 'DEPOSIT', ?)";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(txnSql);
        ) {
            ps.setLong(1, accountNumber);
            ps.setDouble(2, amount);
            ps.executeUpdate();
        } catch (SQLException e) {
            LOG.error("deposit: transaction insert failed (balance already updated!), "
                    + "accountNumber={}, amount={}", accountNumber, amount, e);
            throw e;
        }
        LOG.info("deposit: success, accountNumber={}, amount={}", accountNumber, amount);
    }

    /**
     * Debits the account balance (checking sufficient funds first) and records a WITHDRAWAL transaction row.
     */
    @Override
    public void withdraw(long accountNumber, double amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException {
        LOG.info("withdraw: start, accountNumber={}, amount={}", accountNumber, amount);
        if (amount <= 0) {
            LOG.warn("withdraw: rejected non-positive amount={} for accountNumber={}", amount, accountNumber);
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        // Check account exists and has sufficient balance before deducting.
        String checkSql = "SELECT balance FROM accounts WHERE account_number = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(checkSql);
        ) {
            ps.setLong(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    LOG.warn("withdraw: account not found, accountNumber={}", accountNumber);
                    throw new InvalidAccountException("No account with number " + accountNumber);
                }
                double balance = rs.getDouble("balance");
                if (balance < amount) {
                    LOG.warn("withdraw: insufficient balance, accountNumber={}, available={}, requested={}",
                            accountNumber, balance, amount);
                    throw new InsufficientBalanceException(
                        "Insufficient balance. Available: " + balance);
                }
            }
        } catch (SQLException e) {
            LOG.error("withdraw: balance check failed, accountNumber={}", accountNumber, e);
            throw e;
        }

        // Deduct.
        String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setDouble(1, amount);
            ps.setLong(2, accountNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            LOG.error("withdraw: balance update failed, accountNumber={}, amount={}",
                    accountNumber, amount, e);
            throw e;
        }

        // Record transaction (separate connection — not atomic with the update above).
        String txnSql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, 'WITHDRAWAL', ?)";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(txnSql);
        ) {
            ps.setLong(1, accountNumber);
            ps.setDouble(2, amount);
            ps.executeUpdate();
        } catch (SQLException e) {
            LOG.error("withdraw: transaction insert failed (balance already deducted!), "
                    + "accountNumber={}, amount={}", accountNumber, amount, e);
            throw e;
        }
        LOG.info("withdraw: success, accountNumber={}, amount={}", accountNumber, amount);
    }

    /**
     * Transfers money between two different accounts atomically: both balance updates and both
     * transaction rows are committed together, or all are rolled back on failure.
     * Uses a single JDBC connection with auto-commit disabled.
     */
    @Override
    public void transfer(long fromAccount, long toAccount, double amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException {
        LOG.info("transfer: start, from={}, to={}, amount={}", fromAccount, toAccount, amount);
        if (fromAccount == toAccount) {
            LOG.warn("transfer: rejected same-account transfer, account={}", fromAccount);
            throw new IllegalArgumentException("Sender and receiver must be different accounts.");
        }
        if (amount <= 0) {
            LOG.warn("transfer: rejected non-positive amount={} for from={}, to={}",
                    amount, fromAccount, toAccount);
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        // Shared reference groups the two transaction rows (sender debit, receiver credit).
        String ref = "TXN-" + java.util.UUID.randomUUID().toString().substring(0, 8);
        LOG.info("transfer: reference={}", ref);

        try (Connection conn = db.getConnection()) {
            conn.setAutoCommit(false);
            try {
                // Verify both accounts exist and read sender balance.
                double senderBalance = -1;
                String checkSql = "SELECT balance FROM accounts WHERE account_number = ?";
                try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
                    ps.setLong(1, fromAccount);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            LOG.warn("transfer: sender not found, from={}", fromAccount);
                            throw new InvalidAccountException("No account with number " + fromAccount);
                        }
                        senderBalance = rs.getDouble("balance");
                    }
                    ps.setLong(1, toAccount);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            LOG.warn("transfer: receiver not found, to={}", toAccount);
                            throw new InvalidAccountException("No account with number " + toAccount);
                        }
                    }
                }

                // Ensure sender has enough funds.
                if (senderBalance < amount) {
                    LOG.warn("transfer: insufficient balance, from={}, available={}, requested={}",
                            fromAccount, senderBalance, amount);
                    throw new InsufficientBalanceException(
                        "Insufficient balance. Available: " + senderBalance);
                }

                // Debit sender.
                String debitSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                try (PreparedStatement ps = conn.prepareStatement(debitSql)) {
                    ps.setDouble(1, amount);
                    ps.setLong(2, fromAccount);
                    ps.executeUpdate();
                }

                // Credit receiver.
                String creditSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
                try (PreparedStatement ps = conn.prepareStatement(creditSql)) {
                    ps.setDouble(1, amount);
                    ps.setLong(2, toAccount);
                    ps.executeUpdate();
                }

                // Insert two TRANSFER rows sharing the same transaction_reference.
                String txnSql = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_reference) " +
                                "VALUES (?, 'TRANSFER', ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(txnSql)) {
                    ps.setLong(1, fromAccount);
                    ps.setDouble(2, amount);
                    ps.setString(3, ref);
                    ps.executeUpdate();

                    ps.setLong(1, toAccount);
                    ps.setDouble(2, amount);
                    ps.setString(3, ref);
                    ps.executeUpdate();
                }

                // Commit both balance updates and both transaction rows together.
                conn.commit();
                LOG.info("transfer: committed, reference={}, from={}, to={}, amount={}",
                        ref, fromAccount, toAccount, amount);

            } catch (Exception e) {
                // Any failure at any step rolls back every change made so far.
                LOG.error("transfer: failed and rolling back, from={}, to={}, amount={}",
                        ref, fromAccount, toAccount, amount, e);
                conn.rollback();
                LOG.info("transfer: rollback complete", ref);
                throw e;
            }
        }
    }

    /**
     * Returns all transactions for the given account (oldest first), prints them with a
     * deposit/withdrawal summary, and returns the list for callers/tests.
     * Uses Java 8 Streams + lambdas to compute the summaries.
     */
    @Override
    public List<Transaction> viewTransactionHistory(long accountNumber) throws SQLException, InvalidAccountException {
        LOG.info("viewTransactionHistory: start, accountNumber={}", accountNumber);

        // Ensure the account exists before querying history.
        String checkSql = "SELECT 1 FROM accounts WHERE account_number = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement check = conn.prepareStatement(checkSql);
        ) {
            check.setLong(1, accountNumber);
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    LOG.warn("viewTransactionHistory: account not found, accountNumber={}", accountNumber);
                    throw new InvalidAccountException("No account with number " + accountNumber);
                }
            }
        } catch (SQLException e) {
            LOG.error("viewTransactionHistory: existence check failed, accountNumber={}", accountNumber, e);
            throw e;
        }

        // Fetch all transactions for the account, oldest first.
        List<Transaction> txns = new ArrayList<>();
        String sql = "SELECT transaction_id, account_number, transaction_type, amount, " +
                     "transaction_reference, transaction_date " +
                     "FROM transactions WHERE account_number = ? ORDER BY transaction_date";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setLong(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    txns.add(new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getLong("account_number"),
                        rs.getString("transaction_type"),
                        rs.getDouble("amount"),
                        rs.getString("transaction_reference"),
                        rs.getTimestamp("transaction_date").toLocalDateTime()
                    ));
                }
            }
        } catch (SQLException e) {
            LOG.error("viewTransactionHistory: fetch failed, accountNumber={}", accountNumber, e);
            throw e;
        }

        // Print the history and compute summaries with Streams.
        System.out.println("\nTransaction History for account " + accountNumber + "\n============================================================");
        if (txns.isEmpty()) {
            System.out.println("  (none)");
            LOG.info("viewTransactionHistory: no transactions, accountNumber={}", accountNumber);
        } else {
            for (Transaction t : txns) {
                LocalDateTime dt = t.getTransactionDate();
                DateTimeFormatter fmt = DateTimeFormatter
                        .ofLocalizedDateTime(FormatStyle.MEDIUM)
                        .withLocale(Locale.getDefault());
                String formattedDate = t.getTransactionDate().format(fmt);
                System.out.printf("  %s  %-10s  %.2f  ref=%s%n",
                        formattedDate, t.getTransactionType(),
                        t.getAmount(), t.getTransactionReference());
            }
        }

        // Java 8 Streams + lambdas: filter by type and sum amounts.
        double totalDeposits = txns.stream()
            .filter(t -> "DEPOSIT".equals(t.getTransactionType()))
            .mapToDouble(Transaction::getAmount).sum();
        double totalWithdrawals = txns.stream()
            .filter(t -> "WITHDRAWAL".equals(t.getTransactionType()))
            .mapToDouble(Transaction::getAmount).sum();

        System.out.println("Total deposits: " + totalDeposits);
        System.out.println("Total withdrawals: " + totalWithdrawals);

        LOG.info("viewTransactionHistory: complete, accountNumber={}, txns={}, deposits={}, withdrawals={}",
                accountNumber, txns.size(), totalDeposits, totalWithdrawals);
        return txns;
    }
}