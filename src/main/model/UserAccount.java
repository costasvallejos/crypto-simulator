package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

// Represents a cryptocurrency trading account for a user
public class UserAccount implements Writeable {

    private double balance;
    private double userInvestment;
    private Holdings holdings;
    private TransactionHistory transactionHistory;
    private EventLog eventLog;
    
    // EFFECTS: initializes a new user account with given starting balance, empty transaction history, no holdings
    public UserAccount(double startingBalance) {
        
        this.balance = startingBalance;
        this.userInvestment = startingBalance;
        this.holdings = new Holdings();
        this.transactionHistory = new TransactionHistory();
        this.eventLog = EventLog.getInstance();
    }

    // REQUIRES: amount > 0
    // MODIFIES: this
    // EFFECTS: adds given amount to the user's balance,
    public void deposit(double amount) {
        balance += amount;
        userInvestment += amount;
    }

    // REQUIRES: amount > 0
    // MODIFIES: this
    // EFFECTS: deducts the given amount from the user's balance,
    // returns true if successful, false otherwise.
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            userInvestment -= amount;
            return true;
        }
        return false;
    }

    // REQUIRES: amount > 0
    // MODIFIES: this
    // EFFECTS: buys the specified amount of the given cryptocurrency at market price,  
    // updates the user's holdings, records the transaction, 
    // and returns true if successful, false otherwise.
    public boolean buyCrypto(Crypto crypto, double amount) {
        
        double cost = amount * crypto.getPrice();
        if (cost <= balance) {
            balance -= cost;
            Holding holding = new Holding(crypto, amount); 
            holdings.addHolding(holding); 
            transactionHistory.addTransaction(new Transaction(crypto, amount, "buy"));
            eventLog.logEvent(new Event("Bought " + amount + " " + crypto.getSymbol() 
                    + " at $" + String.format("%.2f", crypto.getPrice())));
            return true;
        }

        return false;
    }

    // REQUIRES: amount > 0
    // MODIFIES: this
    // EFFECTS: sells specified amount of the given cryptocurrency at its current market price,  
    // updates the user's holdings, records the transaction,
    // and returns true if successful, false otherwise.
    public boolean sellCrypto(Crypto crypto, double amount) {
        Holding holding = holdings.findHolding(crypto); // Find the holding for the specified crypto
        if (holding == null || holding.getQuantity() < amount) {
            return false; // Holding not found or insufficient amount
        }

        double saleValue = amount * crypto.getPrice();
        balance += saleValue;

        holding.setQuantity(holding.getQuantity() - amount); // Reduce the holding amount
        if (holding.getQuantity() == 0) {
            holdings.removeHolding(holding); // Remove holding if amount reaches zero
        }

        transactionHistory.addTransaction(new Transaction(crypto, amount, "sell"));
        eventLog.logEvent(new Event("Sold " + amount + " " + crypto.getSymbol() 
                + " at $" + String.format("%.2f", crypto.getPrice())));

        return true;
    }

    // EFFECTS: returns the user's current balance in liquid dollars only
    public double getBalance() {
        return balance;
    }

    // EFFECTS: returns a list of all past transactions made by the user
    public TransactionHistory getTransactionHistory() {
        return transactionHistory;
    }

    // EFFECTS: returns the total value of holdings and money in dollars.
        // EFFECTS: returns the total value of holdings and money in dollars.
    public double getTotalAccountValue() {
        double totalValue = balance;

        // Calculate total value by summing holdings
        for (Holding holding : holdings.getHoldingsList()) {
            double amountHeld = holding.getQuantity();
            totalValue += amountHeld * holding.getCrypto().getPrice();
        }

        return totalValue;
    }

    // EFFECTS: returns the total account growth in dollars.
    public double getTotalGrowthInDollars() {
        return getTotalAccountValue() - userInvestment;
    }

    // EFFECTS: returns the total account growth percentage.
    public double getTotalGrowthInPercentage() {
        if (userInvestment == 0) {
            return 0.0; // Avoid division by zero
        }
        return (getTotalGrowthInDollars() / userInvestment) * 100;
    }

    // EFFECTS: returns all user crypto holdings
    public Holdings getHoldings() {
        return holdings;
    }

    // EFFECTS: returns account users' total investment
    public double getUserInvestment() {
        return userInvestment;
    }

    public void setUserInvestment(double userInvestment) {
        this.userInvestment = userInvestment;
    }

    public void setHoldings(Holdings holdings) {
        this.holdings = holdings;
    }

    public void setTransactionHistory(TransactionHistory transactionHistory) {
        this.transactionHistory = transactionHistory;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("balance", balance);
        json.put("userInvestment", userInvestment);
        json.put("holdings", holdings.holdingsToJson());
        json.put("transactionHistory", transactionHistory.transactionsToJson());
        return json;
    }


}
