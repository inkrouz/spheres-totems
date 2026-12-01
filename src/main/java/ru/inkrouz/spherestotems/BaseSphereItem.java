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

    /** Цвет лора характеристик (задаётся в config.yml). */
    public static volatile String LORE_COLOR = "§a";

    protected BaseSphereItem(String id, String name, String texture) {
        super(id, name, texture);
    }

    /** Показывает характеристики предмета в лоре (+/−), а не эффекты. */
    protected void applyLore(ItemStats stats) {
        List<String> lore = new ArrayList<>();
        lore.add("§7Характеристики:");
        if (stats.attack() != 0) {
            lore.add(LORE_COLOR + "+" + fmt(stats.attack()) + " §7Сила");
        }
        if (stats.defense() != 0) {
            lore.add(LORE_COLOR + "+" + pct(stats.defense()) + " §7Броня");
        }
        if (stats.health() != 0) {
            lore.add(LORE_COLOR + "+" + fmt(stats.health()) + " §7Здоровье");
        }
        if (stats.speed() != 0) {
            lore.add(LORE_COLOR + "+" + fmt(stats.speed()) + " §7Скорость");
        }
        if (stats.kbResistance() != 0) {
            lore.add(LORE_COLOR + "+" + pct(stats.kbResistance()) + " §7Сопр. отбросу");
        }
        if (stats.critChance() != 0) {
            lore.add(LORE_COLOR + "+" + pct(stats.critChance()) + " §7Шанс крита");
        }
        if (stats.lifesteal() != 0) {
            lore.add(LORE_COLOR + "+" + pct(stats.lifesteal()) + " §7Вампиризм");
        }
        if (stats.fireAspect() != 0) {
            lore.add(LORE_COLOR + "+" + fmt(stats.fireAspect()) + "с §7Огн. урон");
        }
        if (stats.regen() != 0) {
            lore.add(LORE_COLOR + "+" + fmt(stats.regen()) + " §7Регенерация");
        }
        setLore(lore.toArray(new String[0]));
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
