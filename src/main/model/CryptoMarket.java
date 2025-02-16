package model;

import java.util.List;

public class CryptoMarket {
     
    // Effects: initializes a new cryptocurrency market with empty list of cryptocurrencies
    public CryptoMarket() {
    }

    // Modifies: this
    // Effects: adds given cryptocurrency to the market
    public void addCrypto(Crypto crypto) {
    }

    // Effects: returns cryptocurrency with the given symbol
    // if not found, return null
    public Crypto getCrypto(String symbol) {
        return null;
    }

    // Effects: returns total number of cryptocurrencies in the market
    public int getCryptoCount() {
        return 0;
    }

    // Effects: returns list of all cryptocurrencies in the market.
    public List<Crypto> getAllCryptos() {
        return null;
    }

    // Effects: returns statistics for the given cryptocurrency symbol
    public String getCryptoStatistics(String symbol) {
        return null;
    }

}
