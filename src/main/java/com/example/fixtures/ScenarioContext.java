package com.example.fixtures;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private Map<String, Object> data;

    public ScenarioContext() {
        data = new HashMap<>();
    }

    public <T> void set(String key, T value) {
        data.put(key, value);
    }

    public <T> T get(String key, Class<T> type) {
        return type.cast(data.get(key));
    }

    public boolean contains(String key) {
        return data.containsKey(key);
    }
}
