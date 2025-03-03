package model;


import org.json.JSONObject;

import persistence.Writeable;

// Represents a cryptocurrency transaction
public class Transaction implements Writeable {

    private Crypto crypto;
    private double amount;
    private String type;
    
    // REQUIRES: amount > 0
    // EFFECTS: initializes a transaction with the given cryptocurrency, amount, and transaction type (buy/sell)
    public Transaction(Crypto crypto, double amount, String type) {
        this.crypto = crypto;
        this.amount = amount;
        this.type = type.toLowerCase();
    }

    // EFFECTS: returns the cryptocurrency involved in this transaction
    public Crypto getCrypto() {
        return crypto;
    }

    // EFFECTS: returns the amount of cryptocurrency involved in this transaction
    public double getAmount() {
        return amount;
    }

    // EFFECTS: returns the type of the transaction (buy/sell)
    public String getType() {
        return type;
    }

    // EFFECTS: returns the total value of the transaction in dollars
    public double getTransactionValue() {
        return crypto.getPrice() * amount;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("crypto", crypto.toJson());
        json.put("amount", amount);
        json.put("type", type);
        return json;
    }
}
