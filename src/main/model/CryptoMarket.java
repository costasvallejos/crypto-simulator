package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

// Represents a market of all available cryptocurrencies
public class CryptoMarket implements Writeable {
    
    private List<Crypto> cryptos;
     
    // EFFECTS: initializes a new cryptocurrency market with empty list of cryptocurrencies
    public CryptoMarket() {
        cryptos = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds given cryptocurrency to the market
    public void addCrypto(Crypto crypto) {
        cryptos.add(crypto);
    }

    // EFFECTS: returns cryptocurrency with the given symbol
    // if not found, return null
    public Crypto getCrypto(String symbol) {
        String upperSymbol = symbol.toUpperCase();
        for (Crypto crypto : cryptos) {
            if (crypto.getSymbol().toUpperCase().equals(upperSymbol)) {
                return crypto;
            }
        }
        return null;
    }

    // EFFECTS: returns total number of cryptocurrencies in the market
    public int getCryptoCount() {
        return cryptos.size();
    }

    // EFFECTS: returns all cryptocurrencies in the market
    public List<Crypto> getMarket() {
        return cryptos;
    }

        // EFFECTS: returns the cryptocurrency at the given index
    public Crypto getCryptoByIndex(int index) {
        return cryptos.get(index);
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("cryptos", cryptosToJson());

        return json;
    }

    // EFFECTS: returns stock list as a JSON array
    public JSONArray cryptosToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Crypto c : cryptos) {
            jsonArray.put(c.toJson());
        }
        return jsonArray;
    }
}
