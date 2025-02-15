package model;

public class Transaction {
    
    // Requires: amount > 0
    // Effects: initializes a transaction with the given cryptocurrency, amount, and transaction type (buy/sell)
    public Transaction(Crypto crypto, double amount, String type) {
    }

    // Effects: returns the cryptocurrency involved in this transaction
    public Crypto getCrypto() {
        return null;
    }

    // Effects: returns the amount of cryptocurrency involved in this transaction
    public double getAmount() {
        return 0;
    }

    // Effects: returns the type of the transaction (buy/sell)
    public String getType() {
        return null;
    }

    // Effects: returns the total value of the transaction in dollars
    public double getTransactionValue() {
        return 0;
    }
}
