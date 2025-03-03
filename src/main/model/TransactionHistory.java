package model;

import java.util.List;

import org.json.JSONArray;

import java.util.ArrayList;

// Represents all the transactions in a user's account history
public class TransactionHistory {
    
    private List<Transaction> transactions;

    // EFFECTS: initializes an empty transaction history
    public TransactionHistory() {
        transactions = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds a transaction to the transaction history
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    // EFFECTS: returns the total number of transactions
    public int getTransactionCount() {
        return transactions.size();
    }

    // EFFECTS: returns a list of all transactions in the order they were added
    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    public Transaction getTransaction(int index) {
        if (index < 0 || index >= transactions.size()) {
            throw new IndexOutOfBoundsException("Invalid transaction index.");
        }
        return transactions.get(index);
    }

    // EFFECTS: returns stock list as a JSON array
    public JSONArray transactionsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Transaction t : transactions) {
            jsonArray.put(t.toJson());
        }
        return jsonArray;
    }
}
