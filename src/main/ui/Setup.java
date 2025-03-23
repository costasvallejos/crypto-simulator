package ui;

import java.util.Scanner;

import model.Crypto;
import model.CryptoMarket;
import model.UserAccount;
import persistence.JsonReader;
import persistence.JsonWriter;

public class Setup {
    private CryptoMarket market;
    private UserAccount account;
    private static final String JSON_STORE_ACCOUNT = "./data/account.json";
    private static final String JSON_STORE_MARKET = "./data/market.json";   
    private JsonWriter jsonWriterAccount;
    private JsonWriter jsonWriterMarket;
    private JsonReader jsonReaderAccount;
    private JsonReader jsonReaderMarket;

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

    public CryptoMarket getCryptos() {
        return market;
    }
}
