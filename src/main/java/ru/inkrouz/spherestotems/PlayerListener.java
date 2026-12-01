package ru.inkrouz.spherestotems;

import cn.nukkit.Player;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.entity.EntityDamageEvent;
import cn.nukkit.event.player.PlayerItemHeldEvent;
import cn.nukkit.event.player.PlayerJoinEvent;
import cn.nukkit.event.player.PlayerQuitEvent;

public final class PlayerListener {

    private final AttributeManager manager;

    public PlayerListener(AttributeManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        manager.onJoin(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        manager.onQuit(event.getPlayer());
    }

    @EventHandler
    public void onItemHeld(PlayerItemHeldEvent event) {
        manager.updateHeld(event.getPlayer(), event.getItem());
    }

    @EventHandler
    public void onDamageByEntity(EntityDamageByEntityEvent event) {
        // Бонус к урону, если атакующий держит сферу/талисман.
        if (event.getDamager() instanceof Player damager) {
            float bonus = manager.attackBonus(damager);
            if (bonus > 0) {
                event.setDamage(event.getDamage() + bonus);
            }
        }

        // Сопротивление отбросу, если жертва держит сферу/талисман.
        if (event.getEntity() instanceof Player victim) {
            float kb = manager.kbResistance(victim);
            if (kb > 0) {
                event.setKnockBack(event.getKnockBack() * (1 - kb));
            }
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        // Поглощение урона, если жертва держит сферу/талисман.
        if (event.getEntity() instanceof Player victim) {
            float defense = manager.defense(victim);
            if (defense > 0) {
                event.setDamage(event.getDamage() * (1 - defense));
            }
        }
    }
}
