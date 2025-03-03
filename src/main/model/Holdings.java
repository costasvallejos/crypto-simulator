package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

public class Holdings {
    private List<Holding> holdingsList;

    // Constructor to initialize the holdings list
    public Holdings() {
        this.holdingsList = new ArrayList<>();
    }

    // Getter for the holdings list
    public List<Holding> getHoldingsList() {
        return holdingsList;
    }

    // Setter for the holdings list
    public void setHoldingsList(List<Holding> holdingsList) {
        this.holdingsList = holdingsList;
    }

    // Add a holding to the list
    public void addHolding(Holding holding) {
        holdingsList.add(holding);
    }

    // Remove a holding from the list
    public void removeHolding(Holding holding) {
        holdingsList.remove(holding);
    }

    public int getSize() {
        return holdingsList.size();
    }

    public Holding findHolding(Crypto crypto) {
        for (Holding holding : holdingsList) {
            if (holding.getCrypto().equals(crypto)) {
                return holding;
            }
        }
        return null; 
    }

        // Get a holding by its index
    public Holding getHoldingByIndex(int index) {
        if (index >= 0 && index < holdingsList.size()) {
            return holdingsList.get(index);
        } else {
            return null; // Return null if the index is out of bounds
        }
    }

    // EFFECTS: returns holdings list as a JSON array
    public JSONArray holdingsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Holding h : holdingsList) {
            jsonArray.put(h.toJson());
        }
        return jsonArray;
    }
}
