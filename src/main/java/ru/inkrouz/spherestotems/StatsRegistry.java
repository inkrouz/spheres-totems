package ru.inkrouz.spherestotems;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class StatsRegistry {

    private final Map<String, ItemStats> stats = new HashMap<>();

    public StatsRegistry(Map<String, Object> raw) {
        Map<String, ItemStats> defaults = SpheresItems.defaults();

        for (Map.Entry<String, Object> entry : raw.entrySet()) {
            String id = entry.getKey();
            ItemStats base = defaults.get(id);

            double attack = base != null ? base.attack() : 0;
            double defense = base != null ? base.defense() : 0;
            double health = base != null ? base.health() : 0;
            double speed = base != null ? base.speed() : 0;
            double kb = base != null ? base.kbResistance() : 0;
            double crit = base != null ? base.critChance() : 0;
            double lifesteal = base != null ? base.lifesteal() : 0;
            double fire = base != null ? base.fireAspect() : 0;
            double regen = base != null ? base.regen() : 0;

            if (entry.getValue() instanceof Map<?, ?> a) {
                if (a.containsKey("attack")) attack = num(a.get("attack"));
                if (a.containsKey("defense")) defense = num(a.get("defense"));
                if (a.containsKey("health")) health = num(a.get("health"));
                if (a.containsKey("speed")) speed = num(a.get("speed"));
                if (a.containsKey("kb_resistance")) kb = num(a.get("kb_resistance"));
                if (a.containsKey("crit_chance")) crit = num(a.get("crit_chance"));
                if (a.containsKey("lifesteal")) lifesteal = num(a.get("lifesteal"));
                if (a.containsKey("fire_aspect")) fire = num(a.get("fire_aspect"));
                if (a.containsKey("regen")) regen = num(a.get("regen"));
            }

            stats.put(id, new ItemStats(attack, defense, health, speed, kb, crit, lifesteal, fire, regen));
        }

        // предметы, которых нет в конфиге, получают дефолты
        for (Map.Entry<String, ItemStats> e : defaults.entrySet()) {
            stats.putIfAbsent(e.getKey(), e.getValue());
        }
    }

    private static double num(Object o) {
        if (o instanceof Number n) {
            return n.doubleValue();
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
