package ui;

import java.util.*;

import model.*;

public class ConsoleApp {
    
    private Scanner input;
    private boolean running;
    private CryptoMarket market;
    private UserAccount account;    
    
    // EFFECTS: Runs the console application
    public ConsoleApp() {
        run();
    }    
    
    // MODIFIES: this
    // EFFECTS: Initializes fields and starts the application loop
    private void run() {
        init();
        while (running) {
            displayMainMenu();
            handleUserInput(input.nextLine().trim().toLowerCase());
        }
        System.out.println("Exiting the application");
    }   
    
    // MODIFIES: this
    // EFFECTS: Initializes market, account, and scanner
    private void init() {
        input = new Scanner(System.in);
        running = true;
        market = new CryptoMarket();
        account = new UserAccount(0);
        Crypto btc = new Crypto("Bitcoin", "BTC", 50000);
        Crypto eth = new Crypto("Ethereum", "ETH", 3500);
        Crypto ada = new Crypto("Cardano", "ADA", 0.75);
        Crypto sol = new Crypto("Solana", "SOL", 120);
        Crypto xrp = new Crypto("Ripple", "XRP", 0.55);
        Crypto doge = new Crypto("Dogecoin", "DOGE", 0.08);
        Crypto dot = new Crypto("Polkadot", "DOT", 6.5);
        Crypto avax = new Crypto("Avalanche", "AVAX", 30);
        market.addCrypto(btc);
        market.addCrypto(eth);
        market.addCrypto(ada);
        market.addCrypto(sol);
        market.addCrypto(xrp);
        market.addCrypto(doge);
        market.addCrypto(dot);
        market.addCrypto(avax);
    }
    
  // EFFECTS: Displays the main menu options
    private void displayMainMenu() {
        System.out.println("\n=== Crypto Trading Simulator ===");
        System.out.println("1 - View Market");
        System.out.println("2 - View Portfolio");
        System.out.println("3 - Buy Cryptocurrency");
        System.out.println("4 - Sell Cryptocurrency");
        System.out.println("5 - Advance Day");
        System.out.println("6 - Deposit Funds");
        System.out.println("7 - Withdraw Funds");
        System.out.println("8 - Exit");
        System.out.print("Choose an option: ");
    }
    
    // MODIFIES: this
    // EFFECTS: Handles user input and executes corresponding actions
    private void handleUserInput(String command) {
        if (command.equals("1")) {
            displayMarket();
        } else if (command.equals("2")) {
            displayPortfolio();
        } else if (command.equals("3")) {
            buyCrypto();
        } else if (command.equals("4")) {
            sellCrypto();
        } else if (command.equals("5")) {
            advanceDay();
        } else if (command.equals("6")) {
            depositFunds();
        } else if (command.equals("7")) {
            withdrawFunds();
        } else if (command.equals("8")) {
            running = false;
        } else {
            System.out.println("Invalid option. Please try again.");
        }
    }

    // EFFECTS: Displays all available cryptocurrencies in the market
    private void displayMarket() {
        System.out.println("\n=== Available Cryptocurrencies ===");
        for (Crypto crypto : market.getMarket()) {
            System.out.println(crypto.getName() + " (" + crypto.getSymbol() + "): $" + crypto.getPrice());
        }
    }

    @SuppressWarnings("methodlength")
    // EFFECTS: Displays the user's portfolio, including balance, holdings, and account growth.
    private void displayPortfolio() {
        System.out.println("\n=== Your Portfolio ===");
        
        System.out.printf("Cash Balance: $%.2f%n", account.getBalance());
        
        if (account.getTransactionHistory().getTransactionCount() == 0) {
            System.out.println("You have no transactions yet.");
        } else {
            System.out.println("\nTransaction History:");
            for (Transaction transaction : account.getTransactionHistory()) {
                String action;
                if (transaction.getType().equals("buy")) {
                    action = "Bought";
                } else {
                    action = "Sold";
                }
                String symbol = transaction.getCrypto().getSymbol();
                double price = transaction.getCrypto().getPrice();
            
                System.out.println(action + " - " + symbol + ": $" + String.format("%.2f", price));
            }
        }

        if (account.getHoldings().getSize() == 0) {
            System.out.println("You don't own any cryptocurrency.");
        } else {
            System.out.println("\nYour Holdings:");
            for (Map.Entry<Crypto, Double> entry : account.getHoldings().entrySet()) {
                Crypto crypto = entry.getKey();
                double amount = entry.getValue();
                double value = amount * crypto.getPrice();

                System.out.printf("%s (%s): %.4f coins | Value: $%.2f%n",
                        crypto.getName(), crypto.getSymbol(), amount, value);
            }
        }

        System.out.printf("\nTotal Account Value: $%.2f%n", account.getTotalAccountValue());
        
        System.out.printf("Total Growth: $%.2f (%.2f%%)%n",
                account.getTotalGrowthInDollars(), account.getTotalGrowthInPercentage());
    }

    // MODIFIES: account
    // EFFECTS: Prompts the user to buy cryptocurrency, processes the purchase, and updates the portfolio.
    private void buyCrypto() {
        System.out.println("\n=== Buy Cryptocurrency ===");

        displayMarket();

        System.out.print("Enter the symbol of the cryptocurrency you want to buy: ");
        String symbol = input.nextLine().trim().toUpperCase();

        Crypto crypto = market.getCrypto(symbol);

        if (crypto == null) {
            System.out.println("Invalid cryptocurrency symbol. Please try again.");
            return;
        }

        System.out.print("Enter the amount you want to buy: ");
        double amount = Double.parseDouble(input.nextLine().trim());

        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a value greater than zero.");
            return;
        }

        if (account.buyCrypto(crypto, amount)) {
            System.out.println("Successfully bought " + amount + " of " + crypto.getName() + ".");
        } else {
            System.out.println("Transaction failed. Insufficient funds.");
        }
    }

    private void sellCrypto() {
        System.out.println("\n=== Sell Cryptocurrency ===");
        System.out.print("Enter cryptocurrency symbol: ");
        String symbol = input.nextLine().trim().toUpperCase();
        
        Crypto crypto = null;
        for (Crypto c : account.getHoldings().keySet()) {
            if (c.getSymbol().equalsIgnoreCase(symbol)) {
                crypto = c;
                break;
            }
        }

        if (crypto == null) {
            System.out.println("You don't own this cryptocurrency.");
            return;
        }

        System.out.print("Enter amount to sell: ");
        double amount = Double.parseDouble(input.nextLine().trim());

        if (account.sellCrypto(crypto, amount)) {
            System.out.println("Sold " + amount + " " + crypto.getSymbol() + ".");
        } else {
            System.out.println("Transaction failed.");
        }
    }

    private void advanceDay() {
        System.out.println("\n=== Advancing Day ===");
    
        for (Crypto crypto : market.getMarket()) {
            double priceChange = Math.random() * 0.05 - 0.025;
            double newPrice = crypto.getPrice() * (1 + priceChange);
            crypto.setPrice(newPrice);
        }

        System.out.println("The market has been updated for the day!");
        System.out.println("New prices for the cryptocurrencies:");
        for (Crypto crypto : market.getMarket()) {
            System.out.println(crypto.getName() + ": " + crypto.getPrice());
        }
    }

    // MODIFIES: account
    // EFFECTS: Prompts the user to deposit funds into their account
    private void depositFunds() {
        System.out.println("\n=== Deposit Funds ===");
        System.out.print("Enter amount to deposit: ");
        double amount = Double.parseDouble(input.nextLine().trim());

        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a value greater than zero.");
            return;
        }

        account.deposit(amount);
        System.out.println("Successfully deposited $" + amount);
    }

    // MODIFIES: account
    // EFFECTS: Prompts the user to withdraw funds from their account
    private void withdrawFunds() {
        System.out.println("\n=== Withdraw Funds ===");
        System.out.print("Enter amount to withdraw: ");
        double amount = Double.parseDouble(input.nextLine().trim());

        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a value greater than zero.");
            return;
        }

        if (account.withdraw(amount)) {
            System.out.println("Successfully withdrew $" + amount);
        } else {
            System.out.println("Insufficient funds. You cannot withdraw more than your current balance.");
        }
    }
    

}
