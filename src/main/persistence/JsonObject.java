package persistence;

import org.json.JSONObject;

// JsonObject interface defines a contract for classes that need to be converted to JSON format.
// Returns a JSONObject which represents the current state of the implementing class.
public interface JsonObject {
    JSONObject toJson();
}
