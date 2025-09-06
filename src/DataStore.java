import java.util.HashMap;
import java.util.Map;

public class DataStore {
    private final Map<String, String> dataStore;
    private final Map<String, Long> expiration;

    public DataStore() {
        dataStore = new HashMap<>();
        expiration = new HashMap<>();
    }

    public boolean set(String key, String value) {
        dataStore.put(key, value);
        expiration.put(key, System.currentTimeMillis() + 5000);
        return true;
    }

    public String get(String key) {
        if(expiration.containsKey(key))
            expiration.put(key, System.currentTimeMillis() + 5000);
        return dataStore.getOrDefault(key, "No Value Found");
    }

    public boolean delete(String key) {
        if(dataStore.containsKey(key)) {
            dataStore.remove(key);
            return true;
        }
        return false;
    }

    public void deleteExpired() {
        for(String key : expiration.keySet()) {
            if(expiration.get(key) < System.currentTimeMillis() + 5000) {
                dataStore.remove(key);
                expiration.remove(key);
            }
        }
    }
}
