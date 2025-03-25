package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Crypto;
import model.CryptoMarket;
import model.UserAccount;
import persistence.JsonReader;
import persistence.JsonWriter;
import javax.swing.JOptionPane;

public class Setup {
    private CryptoMarket market;
    private UserAccount account;
    private UserAccountPanel userAccountPanel;
    private CryptosPanel cryptosPanel;
    private MainMenuPanel mainMenuPanel;
    private static final String JSON_STORE_ACCOUNT = "./data/account.json";
    private static final String JSON_STORE_MARKET = "./data/market.json";   
    private JsonWriter jsonWriterAccount;
    private JsonWriter jsonWriterMarket;
    private JsonReader jsonReaderAccount;
    private JsonReader jsonReaderMarket;
    private CryptoMarketSimulator cms;

    public Setup() {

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
        jsonWriterAccount = new JsonWriter(JSON_STORE_ACCOUNT);
        jsonWriterMarket = new JsonWriter(JSON_STORE_MARKET);
        jsonReaderAccount = new JsonReader(JSON_STORE_ACCOUNT);
        jsonReaderMarket = new JsonReader(JSON_STORE_MARKET);
    }

    public void setCryptoMarketSimulator(CryptoMarketSimulator cms) {
        this.cms = cms;
    }

    public void setCryptosPanel(CryptosPanel cryptosPanel) {
        this.cryptosPanel = cryptosPanel;
    }

    public void setUserAccountPanel(UserAccountPanel userAccountPanel) {
        this.userAccountPanel = userAccountPanel;
    }

    public void setMainMenuPanel(MainMenuPanel mainMenuPanel) {
        this.mainMenuPanel = mainMenuPanel;
    }

    public UserAccount getUserAccount() {
        return account;
    }

    public CryptoMarket getCryptos() {
        return market;
    }

    // MODIFIES: this
    // EFFECTS: generates new prices for each stock and updates net worth accordingly
    public void handleNextDay() {
        for (int i = 0; i < market.getCryptoCount(); i++) {
            Crypto c = market.getCryptoByIndex(i);
            double priceChange = Math.random() * 0.05 - 0.025;
            double newPrice = c.getPrice() * (1 + priceChange);
            c.setPrice(newPrice);
            cryptosPanel.getCryptoPanelList().get(i).setCryptoPriceLabel(newPrice);
        }
        // Update UI with new values after all prices have changed
        userAccountPanel.setNetWorthLabel(Double.toString(account.getTotalAccountValue()));
        userAccountPanel.setProfitLabel(Double.toString(account.getTotalGrowthInDollars()));
    }

    // MODIFIES: this
    // EFFECTS: allow user to purchase X amounts of the stock
    public void handleBuyCrypto(Crypto c) {
        int amount = cryptosPanel.chooseAmount();
        Boolean success = account.buyCrypto(c, amount);
        if (success) {
            userAccountPanel.setFundsLabel(Double.toString(account.getBalance()));
            userAccountPanel.setNetWorthLabel(Double.toString(account.getTotalAccountValue()));
            userAccountPanel.setProfitLabel(Double.toString(account.getTotalGrowthInDollars()));
            userAccountPanel.addTransaction("Bought " + amount + " " + c.getSymbol() + " at $" 
                    + String.format("%.2f", c.getPrice()));
        } else {
            JOptionPane.showMessageDialog(cms, 
                    "Insufficient funds. Available balance: $" 
                    + String.format("%.2f", account.getBalance()),
                    "Transaction Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: allow user to purchase X amounts of the stock
    public void handleSellCrypto(Crypto c) {
        int amount = cryptosPanel.chooseAmount();
        account.sellCrypto(c, amount);
        Boolean success = account.sellCrypto(c, amount);
        if (success) {
            userAccountPanel.setFundsLabel(Double.toString(account.getBalance()));
            userAccountPanel.setNetWorthLabel(Double.toString(account.getTotalAccountValue()));
            userAccountPanel.setProfitLabel(Double.toString(account.getTotalGrowthInDollars()));
            userAccountPanel.addTransaction("Sold " + amount + " " + c.getSymbol() 
                    + " at $" + String.format("%.2f", c.getPrice()));
        } else {
            JOptionPane.showMessageDialog(cms, 
                    "Insufficient holdings or invalid amount",
                    "Transaction Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS: saves profile and market status to file
    public void handleSave() {
        try {
            jsonWriterAccount.open();
            jsonWriterAccount.write(account);
            jsonWriterAccount.close();
            System.out.println("Saved profile status to " + JSON_STORE_ACCOUNT);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE_ACCOUNT);
        }
        try {
            jsonWriterMarket.open();
            jsonWriterMarket.write(market);
            jsonWriterMarket.close();
            System.out.println("Saved market status to " + JSON_STORE_MARKET);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE_MARKET);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads profile and market status from file
    public void handleReload() {
        try {
            account = jsonReaderAccount.readUserAccount();
            System.out.println("Loaded profile status from " + JSON_STORE_ACCOUNT);
            for (int i = 0; i < market.getCryptoCount(); i++) {
                Crypto c = market.getCryptoByIndex(i);
                double price = c.getPrice();
                cryptosPanel.getCryptoPanelList().get(i).setCryptoPriceLabel(price);
            }
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE_ACCOUNT);
        }
        try {
            market = jsonReaderMarket.readCryptoMarket();
            cryptosPanel.updateCryptos(market);
            for (int i = 0; i < market.getCryptoCount(); i++) {
                cryptosPanel.getCryptoPanelList().get(i).setCryptoPriceLabel(market.getCryptoByIndex(i).getPrice());
            }
            market = jsonReaderMarket.readCryptoMarket();
            System.out.println("Loaded market status from " + JSON_STORE_MARKET);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE_MARKET);
        }
    }
}
