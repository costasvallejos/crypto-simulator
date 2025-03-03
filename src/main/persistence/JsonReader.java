package persistence;

import model.*;
import org.json.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

//ATTRIBUTION: I took inspiration from the jsonReader class;
// from JsonSerializationDemo

// Represents a reader that reads data from JSON stored in a file
public class JsonReader {
    
    private String source;
    private Map<String, Crypto> cryptoMap = new HashMap<>();

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: reads a user's account from file and returns it;
    // throws IOException if an error occurs reading data from file
    public UserAccount readUserAccount() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseUserAccount(jsonObject);
    }

    // EFFECTS: reads crypto market from file and returns it;
    // throws IOException if an error occurs reading data from file
    public CryptoMarket readCryptoMarket() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCryptoMarket(jsonObject);
    }

    // EFFECTS: parses user account from JSON object and returns it
    private UserAccount parseUserAccount(JSONObject jsonObject) {
        Double balance = jsonObject.getDouble("balance");
        Double userInvestment = jsonObject.getDouble("userInvestment");

        JSONArray jsonHoldings = jsonObject.getJSONArray("holdings");
        Holdings holdings = parseHoldings(jsonHoldings);

        JSONArray jsonTransactionHistory = jsonObject.getJSONArray("transactionHistory");
        TransactionHistory transactionHistory = parseTransactionHistory(jsonTransactionHistory);

        UserAccount u = new UserAccount(balance);
        u.setHoldings(holdings);
        u.setTransactionHistory(transactionHistory);
        u.setUserInvestment(userInvestment);
        
        return u;
    }

    // EFFECTS: parses crypto market from JSON object and returns it
    private CryptoMarket parseCryptoMarket(JSONObject jsonObject) {
        CryptoMarket market = new CryptoMarket();
        JSONArray jsonCryptos = jsonObject.getJSONArray("cryptos");
    
        for (int i = 0; i < jsonCryptos.length(); i++) {
            JSONObject cryptoObject = jsonCryptos.getJSONObject(i);
            Crypto crypto = parseCrypto(cryptoObject);  // Retrieve the shared instance
            market.addCrypto(crypto);
        }
    
        return market;
    }

    // EFFECTS: parses transaction history from JSON array and returns it
    private TransactionHistory parseTransactionHistory(JSONArray jsonArray) {
        TransactionHistory transactionHistory = new TransactionHistory();
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject t = jsonArray.getJSONObject(i);
            
            JSONObject jsonCrypto = t.getJSONObject("crypto");
            Crypto crypto = parseCrypto(jsonCrypto);

            Double amount = t.getDouble("amount");
            String type = t.getString("type");

            Transaction transaction = new Transaction(crypto, amount, type);
            transactionHistory.addTransaction(transaction);
        }
        return transactionHistory;
    }

    private Crypto parseCrypto(JSONObject cryptoObject) {
        String name = cryptoObject.getString("name");
        String symbol = cryptoObject.getString("symbol");
        double price = cryptoObject.getDouble("price");
    
        if (cryptoMap.containsKey(symbol)) {
            return cryptoMap.get(symbol);  
        } else {
            Crypto crypto = new Crypto(name, symbol, price);
            cryptoMap.put(symbol, crypto);
            return crypto;
        }
    }

    private Holdings parseHoldings(JSONArray jsonHoldings) {
        Holdings holdings = new Holdings();  
    
        for (int i = 0; i < jsonHoldings.length(); i++) {
            JSONObject holdingObject = jsonHoldings.getJSONObject(i);
            
            JSONObject cryptoObject = holdingObject.getJSONObject("crypto");
            Crypto crypto = parseCrypto(cryptoObject);  
            
            Double amount = holdingObject.getDouble("quantity");
            
            Holding holding = new Holding(crypto, amount);
            holdings.addHolding(holding);  
        }
        
        return holdings;
    }
    

}
