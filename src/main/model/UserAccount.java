package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserAccount {

    private double balance;
    private double userInvestment;
    private Map<Crypto, Double> holdings;
    private List<Transaction> transactionHistory;
    
    // EFFECTS: initializes a new user account with given starting balance, empty transaction history, no holdings
    public UserAccount(double startingBalance) {
        
        this.balance = startingBalance;
        this.userInvestment = startingBalance;
        this.holdings = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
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
            holdings.put(crypto, holdings.getOrDefault(crypto, 0.0) + amount);
            transactionHistory.add(new Transaction(crypto, amount, "buy"));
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
        if (!holdings.containsKey(crypto) || holdings.get(crypto) < amount) {
            return false;
        }
    
        double saleValue = amount * crypto.getPrice();
        balance += saleValue;
    
        double newAmount = holdings.get(crypto) - amount;
        if (newAmount > 0) {
            holdings.put(crypto, newAmount);
        } else {
            holdings.remove(crypto); 
        }

        transactionHistory.add(new Transaction(crypto, amount, "sell"));
        return true;
    }

    // EFFECTS: returns the user's current balance in liquid dollars only
    public double getBalance() {
        return balance;
    }

    // EFFECTS: returns a list of all past transactions made by the user
    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    // EFFECTS: returns the total value of holdings and money in dollars.
    public double getTotalAccountValue() {
        
        double totalValue = balance;

        for (Map.Entry<Crypto, Double> entry : holdings.entrySet()) {
            Crypto crypto = entry.getKey();
            double amountHeld = entry.getValue();
            totalValue += amountHeld * crypto.getPrice();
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
    public Map<Crypto, Double> getHoldings() {
        return holdings;
    }

    // EFFECTS: returns account users' total investment
    public double getUserInvestment() {
        return userInvestment;
    }

}
