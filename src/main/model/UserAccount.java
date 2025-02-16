package model;

import java.util.List;

public class UserAccount {
    
    // Effects: initializes a new user account with given starting balance and empty transaction history
    public UserAccount(double startingBalance) {
    }

    // Requires: amount > 0
    // Modifies: this
    // Effects: adds given amount to the user's balance,
    // returns true if successful, false otherwise.
    public boolean deposit(double amount) {
        return false;
    }

    // Requires: amount > 0
    // Modifies: this
    // Effects: deducts the given amount from the user's balance,
    // returns true if successful, false otherwise.
    public boolean withdraw(double amount) {
        return false;
    }

    // Requires: amount > 0
    // Modifies: this
    // Effects: buys the specified amount of the given cryptocurrency at market price,  
    // updates the user's holdings, records the transaction, 
    //and returns true if successful, false otherwise.
    public boolean buyCrypto(Crypto crypto, double amount) {
        return false;
    }

    // REQUIRES: amount > 0
    // MODIFIES: this
    // EFFECTS: sells specified amount of the given cryptocurrency at its current market price,  
    // updates the user's holdings, records the transaction,
    // and returns true if successful, false otherwise.
    public boolean sellCrypto(Crypto crypto, double amount) {
        return false;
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
