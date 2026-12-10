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

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.utility.AccountNumberGenerator;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import java.util.logging.Logger;
import java.util.logging.Level;
public class BankingOperations implements BankOperations {

    private final DBConnection db;
    private static final Logger LOG = Logger.getLogger(BankingOperations.class.getName());
    public BankingOperations() {
        this.db = new DBConnection();
    }

    public BankingOperations(DBConnection db) {
        this.db = db;
    }

    @Override
    public int createCustomer(String name, String email, String phone) throws SQLException {
        String checkSql = "SELECT 1 FROM customers WHERE email = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement check = conn.prepareStatement(checkSql);
        ) {
            check.setString(1, email);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    throw new SQLException("Email already registered: " + email);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        int customerID = -1;
        Customer customer = new Customer(customerID, name, email, phone);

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
                    return keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return -1;
    }

    @Override
    public long createAccount(int customerId, String accountType) throws SQLException, InvalidAccountException {
        if (!"Savings".equalsIgnoreCase(accountType) && !"Current".equalsIgnoreCase(accountType)) {
            throw new InvalidAccountException("Account type must be Savings or Current.");
        }
        
        // Verifies customer with that ID exists
        String checkSql = "SELECT 1 FROM customers WHERE customer_id = ?";
        try (
            Connection conn = db.getConnection();
            PreparedStatement check = conn.prepareStatement(checkSql);
        ) {
            check.setInt(1, customerId);
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    throw new InvalidAccountException("No customer with ID " + customerId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        String sql = "INSERT INTO accounts (customer_id, account_type, balance, created_date) VALUES (?, ?, 0.00, ?)";
        long accountNumber = AccountNumberGenerator.generateAccountNumber();
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            ps.setInt(1, customerId);
            ps.setString(2, accountType);
            ps.setDate(3, java.sql.Date.valueOf(java.time.LocalDate.now()));
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return -1;
    }

	@Override
	public void viewCustomerDetails(int customerId) throws SQLException, InvalidAccountException {
		
		// Make sure customer exists and prints out their id, name, email, and phone
	    String customerSql = "SELECT customer_id, customer_name, email, phone FROM customers WHERE customer_id = ?";
	    try (
	        Connection conn = db.getConnection();
	        PreparedStatement ps = conn.prepareStatement(customerSql);
	    ) {
	        ps.setInt(1, customerId);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                throw new InvalidAccountException("No customer with ID " + customerId);
	            }
	            System.out.println("Customer ID: " + rs.getInt("customer_id"));
	            System.out.println("Name:        " + rs.getString("customer_name"));
	            System.out.println("Email:       " + rs.getString("email"));
	            System.out.println("Phone:       " + rs.getString("phone"));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw e;
	    }

	    // Print the accounts belonging to the customer with the specified id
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
	        e.printStackTrace();
	        throw e;
	    }
	    }
		
	}

	@Override
	public double checkBalance(long accountNumber) throws SQLException, InvalidAccountException {
	    String sql = "SELECT balance FROM accounts WHERE account_number = ?";
	    try (
	        Connection conn = db.getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	    ) {
	        ps.setLong(1, accountNumber);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getDouble("balance");
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw e;
	    }
	    throw new InvalidAccountException("No account with number " + accountNumber);
	}

	@Override
	public void deposit(long accountNumber, double amount) throws SQLException, InvalidAccountException {
	    if (amount <= 0) {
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
	            throw new InvalidAccountException("No account with number " + accountNumber);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw e;
	    }

	    String txnSql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, 'DEPOSIT', ?)";
	    try (
	        Connection conn = db.getConnection();
	        PreparedStatement ps = conn.prepareStatement(txnSql);
	    ) {
	        ps.setLong(1, accountNumber);
	        ps.setDouble(2, amount);
	        ps.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw e;
	    }
		
	}

	@Override
	public void withdraw(long accountNumber, double amount)
			throws SQLException, InvalidAccountException, InsufficientBalanceException {
		  if (amount <= 0) {
		        throw new IllegalArgumentException("Amount must be greater than zero.");
		    }

		    // 1. Check account exists + get current balance
		    String checkSql = "SELECT balance FROM accounts WHERE account_number = ?";
		    try (
		        Connection conn = db.getConnection();
		        PreparedStatement ps = conn.prepareStatement(checkSql);
		    ) {
		        ps.setLong(1, accountNumber);
		        try (ResultSet rs = ps.executeQuery()) {
		            if (!rs.next()) {
		                throw new InvalidAccountException("No account with number " + accountNumber);
		            }
		            double balance = rs.getDouble("balance");
		            if (balance < amount) {
		                throw new InsufficientBalanceException(
		                    "Insufficient balance. Available: " + balance);
		            }
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		        throw e;
		    }

		    // 2. Deduct
		    String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
		    try (
		        Connection conn = db.getConnection();
		        PreparedStatement ps = conn.prepareStatement(sql);
		    ) {
		        ps.setDouble(1, amount);
		        ps.setLong(2, accountNumber);
		        ps.executeUpdate();
		    } catch (SQLException e) {
		        e.printStackTrace();
		        throw e;
		    }

		    // 3. Record transaction
		    String txnSql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, 'WITHDRAWAL', ?)";
		    try (
		        Connection conn = db.getConnection();
		        PreparedStatement ps = conn.prepareStatement(txnSql);
		    ) {
		        ps.setLong(1, accountNumber);
		        ps.setDouble(2, amount);
		        ps.executeUpdate();
		    } catch (SQLException e) {
		        e.printStackTrace();
		        throw e;
		    }
		
	}

	@Override
	public void transfer(long fromAccount, long toAccount, double amount)
			throws SQLException, InvalidAccountException, InsufficientBalanceException {
		   if (fromAccount == toAccount) {
		        throw new IllegalArgumentException("Sender and receiver must be different accounts.");
		    }
		    if (amount <= 0) {
		        throw new IllegalArgumentException("Amount must be greater than zero.");
		    }

		    String ref = "TXN-" + java.util.UUID.randomUUID().toString().substring(0, 8);

		    try (Connection conn = db.getConnection()) {
		        conn.setAutoCommit(false);
		        try {
		            // 1. Verify both accounts exist (and get sender balance)
		            double senderBalance = -1;
		            String checkSql = "SELECT balance FROM accounts WHERE account_number = ?";
		            try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
		                ps.setLong(1, fromAccount);
		                try (ResultSet rs = ps.executeQuery()) {
		                    if (!rs.next()) {
		                        throw new InvalidAccountException("No account with number " + fromAccount);
		                    }
		                    senderBalance = rs.getDouble("balance");
		                }
		                ps.setLong(1, toAccount);
		                try (ResultSet rs = ps.executeQuery()) {
		                    if (!rs.next()) {
		                        throw new InvalidAccountException("No account with number " + toAccount);
		                    }
		                }
		            }

		            // 2. Check balance
		            if (senderBalance < amount) {
		                throw new InsufficientBalanceException(
		                    "Insufficient balance. Available: " + senderBalance);
		            }

		            // 3. Deduct from fromAccount (sender)
		            String debitSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
		            try (PreparedStatement ps = conn.prepareStatement(debitSql)) {
		                ps.setDouble(1, amount);
		                ps.setLong(2, fromAccount);
		                ps.executeUpdate();
		            }

		            // 4. Give money to toAccount (receiver)
		            String creditSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
		            try (PreparedStatement ps = conn.prepareStatement(creditSql)) {
		                ps.setDouble(1, amount);
		                ps.setLong(2, toAccount);
		                ps.executeUpdate();
		            }

		            // 5. Insert two transaction rows with the same reference, one for the receiver and one for the sender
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

		            // 6. Commit
		            conn.commit();
//		            LOG.info("Transfer " + ref + ": " + fromAccount + " -> " + toAccount + " amount=" + amount);

		        } catch (Exception e) {
		            conn.rollback();
		            LOG.log(java.util.logging.Level.SEVERE, "Transfer failed, rolled back", e);
		            throw e;
		        } 
		    }
		
	}

	@Override
	public List<Transaction> viewTransactionHistory(long accountNumber) throws SQLException, InvalidAccountException {
		
	    // 1. Verify account exists
	    String checkSql = "SELECT 1 FROM accounts WHERE account_number = ?";
	    try (
	        Connection conn = db.getConnection();
	        PreparedStatement check = conn.prepareStatement(checkSql);
	    ) {
	        check.setLong(1, accountNumber);
	        try (ResultSet rs = check.executeQuery()) {
	            if (!rs.next()) {
	                throw new InvalidAccountException("No account with number " + accountNumber);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw e;
	    }

	    // 2. Fetch transactions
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
	        e.printStackTrace();
	        throw e;
	    }

	    // 3. Print transactions
	    System.out.println("\nTransaction History for account " + accountNumber + "\n====================");
	    if (txns.isEmpty()) {
	        System.out.println("  (none)");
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

	    double totalDeposits = txns.stream()
	        .filter(t -> "DEPOSIT".equals(t.getTransactionType()))
	        .mapToDouble(Transaction::getAmount).sum();
	    double totalWithdrawals = txns.stream()
	        .filter(t -> "WITHDRAWAL".equals(t.getTransactionType()))
	        .mapToDouble(Transaction::getAmount).sum();

	    System.out.println("Total deposits: " + totalDeposits);
	    System.out.println("Total withdrawals: " + totalWithdrawals);

	    return txns;
	}
	

 
}