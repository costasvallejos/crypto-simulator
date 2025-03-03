package persistence;

import org.json.JSONObject;

//ATTRIBUTION: I took inspiration from the Writeable class;
// from JsonSerializationDemo

public interface Writeable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
