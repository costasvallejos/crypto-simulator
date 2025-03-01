package persistence;

import model.*;
import org.json.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

// Represents a reader that reads data from JSON stored in a file
public class JsonReader {

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null;
    }

    // EFFECTS: reads a user's account from file and returns it;
    // throws IOException if an error occurs reading data from file
    public UserAccount readUserAccount(Map<String, Crypto> marketCryptos) throws IOException {
        return null;
    }

    // EFFECTS: reads crypto market from file and returns it;
    // throws IOException if an error occurs reading data from file
    public CryptoMarket readCryptoMarket() throws IOException {
        return null;
    }

    // EFFECTS: parses user account from JSON object and returns it
    private UserAccount parseUserAccount(JSONObject jsonObject, Map<String, Crypto> marketCryptos) {
        return null;
    }

    // EFFECTS: parses crypto market from JSON object and returns it
    private CryptoMarket parseCryptoMarket(JSONObject jsonObject) {
        return null;
    }

    // EFFECTS: parses transaction history from JSON array and returns it
    private TransactionHistory parseTransactionHistory(JSONArray jsonArray) {
        return null;
    }

    // EFFECTS: parses list of user's cryptos and returns a map of crypto name and amount
    private Map<String, Integer> parseOwnedCryptos(JSONObject jsonOwnedCryptos, Map<String, Crypto> marketCryptos) {
        return null;
    }

    // EFFECTS: parses list of cryptos from JSON array and returns it as a list
    private List<Crypto> parseCryptos(JSONArray jsonArray) {
        return null;
    }
}
