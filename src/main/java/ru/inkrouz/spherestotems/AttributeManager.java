package ru.inkrouz.spherestotems;

import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.entity.data.attribute.EntityMovementSpeedModifier;
import cn.nukkit.item.Item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class AttributeManager {

    private static final String SPEED_MODIFIER_ID = "spheres_totems:speed";
    private static final double MAX_DEFENSE = 0.8;

    private final StatsRegistry registry;
    private final Map<UUID, Integer> baselineHealth = new HashMap<>();
    private final Map<UUID, Float> baselineSpeed = new HashMap<>();

    public AttributeManager(StatsRegistry registry) {
        this.registry = registry;
    }

    public void onJoin(Player player) {
        UUID id = player.getUniqueId();
        baselineHealth.put(id, player.getMaxHealth());
        baselineSpeed.put(id, player.getMovementSpeed());
        recompute(player);
    }

    public void onQuit(Player player) {
        UUID id = player.getUniqueId();
        revert(player);
        baselineHealth.remove(id);
        baselineSpeed.remove(id);
    }

    private List<Item> equippedItems(Player player) {
        List<Item> items = new ArrayList<>();
        items.add(player.getInventory().getItemInHand());
        items.add(player.getOffhandInventory().getItem(0));
        for (Item armor : player.getInventory().getArmorContents()) {
            if (armor != null && !armor.isNull()) {
                items.add(armor);
            }
        }
        return items;
    }

    /** Суммарные характеристики со всех надетых предметов (рука + оффхенд + броня). */
    public ItemStats aggregate(Player player) {
        double attack = 0, defense = 0, health = 0, speed = 0, kb = 0;
        double crit = 0, lifesteal = 0, fire = 0, regen = 0;
        for (Item item : equippedItems(player)) {
            ItemStats s = registry.get(item.getNamespaceId());
            if (s == null) {
                continue;
            }
            attack += s.attack();
            defense += s.defense();
            health += s.health();
            speed += s.speed();
            kb += s.kbResistance();
            crit += s.critChance();
            lifesteal += s.lifesteal();
            fire += s.fireAspect();
            regen += s.regen();
        }
        return new ItemStats(attack, Math.min(defense, MAX_DEFENSE), health, speed, kb, crit, lifesteal, fire, regen);
    }

    /** Пересчитывает постоянные атрибуты (здоровье/скорость) по текущей экипировке. */
    public void recompute(Player player) {
        ItemStats stats = aggregate(player);
        UUID id = player.getUniqueId();

        int baseHealth = baselineHealth.getOrDefault(id, player.getMaxHealth());
        player.setMaxHealth(baseHealth + (int) Math.round(stats.health()));

        float baseSpeed = baselineSpeed.getOrDefault(id, player.getMovementSpeed());
        player.removeMovementSpeedModifier(SPEED_MODIFIER_ID);
        if (stats.speed() != 0) {
            player.addMovementSpeedModifier(new EntityMovementSpeedModifier(
                    SPEED_MODIFIER_ID, (float) stats.speed(), EntityMovementSpeedModifier.Operation.ADD));
        }
    }

    public void revert(Player player) {
        UUID id = player.getUniqueId();
        int baseHealth = baselineHealth.getOrDefault(id, player.getMaxHealth());
        player.setMaxHealth(baseHealth);
        player.removeMovementSpeedModifier(SPEED_MODIFIER_ID);
    }

    // ---- живые характеристики для событий урона ----

    public double attack(Player player) {
        return aggregate(player).attack();
    }

    public double defense(Player player) {
        return aggregate(player).defense();
    }

    public double kbResistance(Player player) {
        return aggregate(player).kbResistance();
    }

    public double critChance(Player player) {
        return aggregate(player).critChance();
    }

    public double lifesteal(Player player) {
        return aggregate(player).lifesteal();
    }

    public double fireAspect(Player player) {
        return aggregate(player).fireAspect();
    }

    public double regen(Player player) {
        return aggregate(player).regen();
    }

    /** Тик регенерации (вызывается планировщиком раз в секунду). */
    public void regenTick() {
        for (Player player : Server.getInstance().getOnlinePlayers().values()) {
            double r = regen(player);
            if (r > 0 && player.getHealth() < player.getMaxHealth()) {
                player.heal((float) r);
            }
        }
    }
}
