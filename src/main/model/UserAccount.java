package model;

import java.util.List;

public class UserAccount {
    
    // Effects: initializes a new user account with given starting balance and empty transaction history
    public UserAccount(double startingBalance) {
    }

    // Requires: amount > 0
    // Modifies: this
    // Effects: adds given amount to the user's balance
    public void deposit(double amount) {
    }

    // Requires: amount > 0
    // Modifies: this
    // Effects: deducts the given amount from the user's balance
    public void withdraw(double amount) {
    }

    // Requires: amount > 0 && user has enough balance to buy at current market price
    // Modifies: this
    // Effects: buys the specified amount of the given cryptocurrency at market price 
    //          and records the transaction
    public void buyCrypto(Crypto crypto, double amount) {
    }

    // Requires: amount > 0 && user owns at least the specified amount of the given cryptocurrency
    // Modifies: this
    // Effects: sells specified amount of the given cryptocurrency at market price 
    //          and updates the user's balance. Records the transaction
    public void sellCrypto(Crypto crypto, double amount) {
    }

    // Effects: returns summary of user's account, including balance, 
    // crypto holdings, and overall performance over time.
    public String getAccountSummary() {
        return null;
    }


    // Effects: returns the user's current balance
    public double getBalance() {
        return 0;
    }

    // Effects: returns a list of all past transactions made by the user
    public List<Transaction> getTransactionHistory() {
        return null;
    }
}
