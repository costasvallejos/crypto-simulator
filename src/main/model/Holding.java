package model;

import org.json.JSONObject;

import persistence.Writeable;

// Represents a cryptocurrency in user's account
public class Holding implements Writeable {
    
    private Crypto crypto;
    private double quantity;

    public Holding(Crypto crypto, Double quantity) {
        this.crypto = crypto;
        this.quantity = quantity;
    }
    
    // Returns crypto field
    public Crypto getCrypto() {
        return crypto;
    }

    // Setter for the crypto field
    public void setCrypto(Crypto crypto) {
        this.crypto = crypto;
    }

    // Getter for the quantity field
    public double getQuantity() {
        return quantity;
    }

    // Setter for the quantity field
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("crypto", crypto.toJson());
        json.put("quantity", quantity);
        return json;
    }
}
