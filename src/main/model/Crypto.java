package model;

import java.util.List;

import org.json.JSONObject;

import persistence.Writeable;

import java.util.ArrayList;

// Represents a singular cryptocurrency available for purchase
public class Crypto implements Writeable {

    private String symbol;
    private String name;
    private double price;
    private List<Double> dailyValues;

    // REQUIRES: price > 0
    // EFFECTS: initializes a cryptocurrency
    public Crypto(String name, String symbol, double price) {
        this.symbol = symbol;
        this.name = name;
        this.dailyValues = new ArrayList<>();
        setPrice(price);
    }

    // EFFECTS: returns the name of the cryptocurrency
    public String getName() {
        return name;
    }

    // EFFECTS: returns the ticker symbol
    public String getSymbol() {
        return symbol;
    }

    // EFFECTS: returns the current price.
    public double getPrice() {
        return price;
    }

    //EFFECTS: return historical daily values
    public List<Double> getDailyValues() {
        return dailyValues;
    }

    // REQUIRES: newPrice > 0
    // MODIFIES: this
    // EFFECTS: updates the current price of the cryptocurrency.
    public void setPrice(double newPrice) {
        this.price = newPrice;
        addDailyValue(newPrice);
    }

    // REQUIRES: newPrice > 0
    // MODIFIES: this
    // EFFECTS: adds newPrice to the crypto's historical daily values
    public void addDailyValue(double newPrice) {
        dailyValues.add(newPrice);
    }

    // EFFECTS: calculates and returns the 24-hour price change
    public double calculateDailyPriceChange() {
        if (dailyValues.size() > 1) {
            double previousPrice = dailyValues.get(dailyValues.size() - 2);
            return ((price - previousPrice) / previousPrice) * 100;
        }
        return 0.0;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("symbol", symbol);
        json.put("name", name);
        json.put("price", price);
        json.put("dailyValues", dailyValues);

        return json;
    }

    
}