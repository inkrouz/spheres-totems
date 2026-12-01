package ru.inkrouz.spherestotems;

import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.plugin.PluginBase;
import cn.nukkit.registry.Registries;

import java.util.List;

public final class Main extends PluginBase {

    private StatsRegistry statsRegistry;
    private AttributeManager attributeManager;

    @Override
    public void onLoad() {
        try {
            Registries.ITEM.registerCustom(List.of(
                    SpheresItems.Iaso1.class,
                    SpheresItems.Abanta3.class,
                    SpheresItems.Filona4.class,
                    SpheresItems.Epilona6.class,
                    SpheresItems.Afina9.class,
                    SpheresItems.Dragon11.class,
                    SpheresItems.Apalona13.class,
                    SpheresItems.Fantom15.class,
                    SpheresItems.Astr18.class,
                    SpheresItems.Erida.class,
                    SpheresItems.Chaosa.class,
                    SpheresItems.Totem1.class,
                    SpheresItems.Totem2.class,
                    SpheresItems.Totem3.class,
                    SpheresItems.Totem4.class,
                    SpheresItems.Totem5.class,
                    SpheresItems.Totem6.class,
                    SpheresItems.Totem7.class,
                    SpheresItems.Totem8.class
            ));
        } catch (Exception e) {
            getLogger().warning("Не удалось зарегистрировать кастомные предметы: " + e.getMessage());
        }
    }

    @Override
    public void onEnable() {
        saveDefaultConfig();

        Object color = getConfig().get("lore-color", "§a");
        if (color != null) {
            BaseSphereItem.LORE_COLOR = color.toString();
        }

        this.statsRegistry = new StatsRegistry(getConfig().getSection("items").getAll());
        this.attributeManager = new AttributeManager(statsRegistry);
        getServer().getEventBus().subscribe(new PlayerListener(attributeManager));

        getServer().getScheduler().scheduleRepeatingTask(this, () -> attributeManager.regenTick(), 20);

        getLogger().info("SpheresTotems включён");
    }

    @Override
    public void onDisable() {
        if (attributeManager != null) {
            for (Player player : Server.getInstance().getOnlinePlayers().values()) {
                attributeManager.onQuit(player);
            }
        }
    }
}
