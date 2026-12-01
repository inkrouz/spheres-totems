package ru.inkrouz.spherestotems;

import cn.nukkit.Player;
import cn.nukkit.entity.data.attribute.EntityMovementSpeedModifier;
import cn.nukkit.item.Item;
import cn.nukkit.Server;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Применяет характеристики предмета, пока он находится в руке игрока.
 * При смене/выбросе предмета — откатывает к базовым значениям.
 */
public final class AttributeManager {

    private static final String SPEED_MODIFIER_ID = "spheres_totems:speed";

    private final StatsRegistry registry;
    private final Map<UUID, Integer> baselineHealth = new HashMap<>();
    private final Map<UUID, String> appliedItem = new HashMap<>();

    public AttributeManager(StatsRegistry registry) {
        this.registry = registry;
    }

    public void onJoin(Player player) {
        baselineHealth.put(player.getUniqueId(), player.getMaxHealth());
    }

    public void onQuit(Player player) {
        UUID id = player.getUniqueId();
        revert(player);
        baselineHealth.remove(id);
        appliedItem.remove(id);
    }

    public void updateHeld(Player player, Item held) {
        String itemId = held == null ? "" : held.getNamespaceId();
        String current = appliedItem.get(player.getUniqueId());
        if (itemId.equals(current)) {
            return;
        }

        revert(player);
        appliedItem.put(player.getUniqueId(), itemId);

        ItemStats stats = registry.get(itemId);
        if (stats == null) {
            return;
        }

        if (stats.health() != 0) {
            int base = baselineHealth.getOrDefault(player.getUniqueId(), player.getMaxHealth());
            player.setMaxHealth(base + (int) Math.round(stats.health()));
        }

        if (stats.speed() != 0) {
            player.addMovementSpeedModifier(new EntityMovementSpeedModifier(
                    SPEED_MODIFIER_ID,
                    (float) stats.speed(),
                    EntityMovementSpeedModifier.Operation.ADD
            ));
        }
    }

    public void revert(Player player) {
        UUID id = player.getUniqueId();
        String itemId = appliedItem.remove(id);
        if (itemId == null) {
            return;
        }

        ItemStats stats = registry.get(itemId);
        if (stats == null) {
            return;
        }

        if (stats.health() != 0) {
            int base = baselineHealth.getOrDefault(id, player.getMaxHealth());
            player.setMaxHealth(base);
        }

        if (stats.speed() != 0) {
            player.removeMovementSpeedModifier(SPEED_MODIFIER_ID);
        }
    }

    public void revertAll() {
        for (Player player : Server.getInstance().getOnlinePlayers().values()) {
            revert(player);
        }
    }

    public float attackBonus(Player player) {
        ItemStats stats = registry.get(player.getInventory().getItemInHand().getNamespaceId());
        return stats == null ? 0f : (float) stats.attack();
    }

    public float defense(Player player) {
        ItemStats stats = registry.get(player.getInventory().getItemInHand().getNamespaceId());
        return stats == null ? 0f : (float) stats.defense();
    }

    public float kbResistance(Player player) {
        ItemStats stats = registry.get(player.getInventory().getItemInHand().getNamespaceId());
        return stats == null ? 0f : (float) stats.kbResistance();
    }
}
