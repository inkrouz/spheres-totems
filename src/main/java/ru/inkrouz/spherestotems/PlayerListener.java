package ru.inkrouz.spherestotems;

import cn.nukkit.Player;
import cn.nukkit.entity.Entity;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.entity.EntityDamageByEntityEvent;
import cn.nukkit.event.entity.EntityDamageEvent;
import cn.nukkit.event.inventory.InventoryTransactionEvent;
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
        manager.recompute(event.getPlayer());
    }

    @EventHandler
    public void onInventoryTransaction(InventoryTransactionEvent event) {
        Player player = event.getTransaction().getSource();
        if (player != null) {
            manager.recompute(player);
        }
    }

    @EventHandler
    public void onDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player damager) {
            double damage = event.getDamage();

            if (manager.critChance(damager) > 0 && Math.random() < manager.critChance(damager)) {
                damage *= 2;
            }
            damage += manager.attack(damager);
            event.setDamage((float) damage);

            double lifesteal = manager.lifesteal(damager);
            if (lifesteal > 0) {
                damager.heal((float) (damage * lifesteal));
            }

            double fire = manager.fireAspect(damager);
            if (fire > 0 && event.getEntity() instanceof Entity target) {
                target.setOnFire((int) Math.round(fire));
            }
        }

        if (event.getEntity() instanceof Player victim) {
            double kb = manager.kbResistance(victim);
            if (kb > 0) {
                event.setKnockBack(event.getKnockBack() * (float) (1 - kb));
            }
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player victim) {
            double defense = manager.defense(victim);
            if (defense > 0) {
                event.setDamage((float) (event.getDamage() * (1 - defense)));
            }
        }
    }
}
