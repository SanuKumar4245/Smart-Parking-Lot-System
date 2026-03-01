package repository;

import model.Transaction;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository for storing completed parking transactions
 * Thread-safe for concurrent operations
 * Handles transaction persistence, retrieval, and analytics
 */
public class TransactionRepository {
    private final ConcurrentHashMap<String, Transaction> transactions;
    private final AtomicLong transactionCounter;

    public TransactionRepository() {
        this.transactions = new ConcurrentHashMap<>();
        this.transactionCounter = new AtomicLong(1);
    }

    /**
     * Generate next transaction ID
     */
    public String generateTransactionId() {
        return "TXN-" + String.format("%06d", transactionCounter.getAndIncrement());
    }

    /**
     * Save a transaction
     */
    public void saveTransaction(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
    }

    /**
     * Get a transaction by ID
     */
    public Transaction getTransaction(String transactionId) {
        return transactions.get(transactionId);
    }

    /**
     * Get all transactions
     */
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions.values());
    }

    /**
     * Get total revenue
     */
    public double getTotalRevenue() {
        return transactions.values().stream()
                .mapToDouble(Transaction::getFee)
                .sum();
    }

    /**
     * Get transaction count
     */
    public int getTransactionCount() {
        return transactions.size();
    }
}

