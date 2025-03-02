package persistence;

import model.*;
import org.json.JSONObject;


import java.io.*;

// Represents a writer that writes JSON representation of a user's account;
// and current market status to file
public class JsonWriter {
    
    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of user's account to file
    public void write(UserAccount u) {
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of current crypto market to file
    public void write(CryptoMarket m) {
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
    }

}
