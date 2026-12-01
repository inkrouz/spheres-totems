package ru.inkrouz.spherestotems;

import cn.nukkit.item.customitem.CustomItemDefinition;
import cn.nukkit.item.customitem.ItemCustom;
import cn.nukkit.network.protocol.types.inventory.creative.CreativeItemCategory;

import java.util.ArrayList;
import java.util.List;

/**
 * Базовый класс для всех сфер и талисманов.
 * Текстуры берутся из ресурспака ANARCY (item_texture.json).
 */
public abstract class BaseSphereItem extends ItemCustom {

    protected BaseSphereItem(String id, String name, String texture) {
        super(id, name, texture);
    }

    /**
     * Показывает характеристики предмета в виде лора (+/−), а не эффектов.
     */
    protected void applyLore(ItemStats stats) {
        List<String> lore = new ArrayList<>();
        lore.add("§7Характеристики:");
        if (stats.attack() != 0) {
            lore.add("§a+" + fmt(stats.attack()) + " §7Сила");
        }
        if (stats.defense() != 0) {
            lore.add("§a+" + pct(stats.defense()) + " §7Броня");
        }
        if (stats.health() != 0) {
            lore.add("§a+" + fmt(stats.health()) + " §7Здоровье");
        }
        if (stats.speed() != 0) {
            lore.add("§a+" + fmt(stats.speed()) + " §7Скорость");
        }
        if (stats.kbResistance() != 0) {
            lore.add("§a+" + pct(stats.kbResistance()) + " §7Сопр. отбросу");
        }
        setLore(lore);
    }

    private static String fmt(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        return String.format("%.2f", value).replace(',', '.');
    }

    private static String pct(double value) {
        return fmt(value * 100) + "%";
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this, CreativeItemCategory.ITEMS).build();
    }
}
