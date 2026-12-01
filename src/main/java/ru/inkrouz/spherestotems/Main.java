package ru.inkrouz.spherestotems;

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

        this.statsRegistry = new StatsRegistry(getConfig().getSection("items").getAll());
        this.attributeManager = new AttributeManager(statsRegistry);

        getServer().getEventBus().subscribe(new PlayerListener(attributeManager));

        getLogger().info("SpheresTotems включён — характеристики сфер и талисманов активны.");
    }

    @Override
    public void onDisable() {
        if (attributeManager != null) {
            attributeManager.revertAll();
        }
    }
}
