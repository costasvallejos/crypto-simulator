package model;

import java.util.List;

import org.json.JSONArray;

import java.util.ArrayList;

// Represents all the transactions in a user's account history
public class TransactionHistory {
    
    private List<Transaction> transactions;
    private EventLog eventLog;
    private String lastSelectedFilter;

    // EFFECTS: initializes an empty transaction history
    public TransactionHistory() {
        transactions = new ArrayList<>();
        eventLog = EventLog.getInstance();
        lastSelectedFilter = "All Cryptocurrencies";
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

    // EFFECTS: returns a filtered list of transactions for the given cryptocurrency symbol
    public List<Transaction> getFilteredTransactions(String symbol) {
        List<Transaction> filteredTransactions = new ArrayList<>();
        int count = 0;
        
        for (Transaction transaction : transactions) {
            if (symbol.equals("All Cryptocurrencies") || transaction.getCrypto().getSymbol().equals(symbol)) {
                filteredTransactions.add(transaction);
                count++;
            }
        }
        
        // Only log if the filter selection has changed
        if (!symbol.equals(lastSelectedFilter)) {
            eventLog.logEvent(new Event("Filtered transactions to show " + count + " transactions for " + symbol));
            lastSelectedFilter = symbol;
        }
        
        return filteredTransactions;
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
