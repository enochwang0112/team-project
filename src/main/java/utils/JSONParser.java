package utils;

import org.json.JSONObject;

import java.util.logging.Logger;

public final class JSONParser {
    private static final Logger LOGGER =
            Logger.getLogger(JSONParser.class.getName());

    private JSONParser() {
        // Only static methods, so this class is never instantiated
    }

    /**
     * Finds the value of key within JSON.
     *
     * @param key  The key to look for.
     * @param jsonText The JSON string to look through.
     * @return     The value at key.
     */
    public static Object findProperty(final String key, final String jsonText) {
        try  {
            JSONObject json = new JSONObject(jsonText);
            return json.get(key);
        } catch (Exception e) {
            LOGGER.warning(e.getMessage());
            return "";
        }
    }

    /**
     * Creates a new JSON String with a single property.
     *
     * @param key   The key of the property.
     * @param value Value of the property.
     * @return      A JSON string with the above key-value pair.
     */
    public static String createSingleJSON(final String key,
            final Object value) {
        try {
            JSONObject json = new JSONObject();
            json.put(key, value);
            return json.toString();
        } catch (Exception e) {
            LOGGER.warning(e.getMessage());
            return "";
        }
    }
}
