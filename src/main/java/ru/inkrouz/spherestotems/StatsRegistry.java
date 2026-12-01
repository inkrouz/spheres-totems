package ru.inkrouz.spherestotems;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Загружает характеристики предметов из config.yml.
 */
public final class StatsRegistry {

    private final Map<String, ItemStats> stats = new HashMap<>();

    public StatsRegistry(Map<String, Object> raw) {
        for (Map.Entry<String, Object> entry : raw.entrySet()) {
            Object value = entry.getValue();
            if (!(value instanceof Map<?, ?> attrs)) {
                continue;
            }
            stats.put(entry.getKey(), new ItemStats(
                    num(attrs.get("attack")),
                    num(attrs.get("defense")),
                    num(attrs.get("health")),
                    num(attrs.get("speed")),
                    num(attrs.get("kb_resistance"))
            ));
        }
    }

    private static double num(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        return 0.0;
    }

    public ItemStats get(String itemId) {
        return stats.get(itemId);
    }

    public Map<String, ItemStats> all() {
        return Collections.unmodifiableMap(stats);
    }
}
