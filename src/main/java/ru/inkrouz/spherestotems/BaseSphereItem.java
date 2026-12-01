package ru.inkrouz.spherestotems;

import cn.nukkit.item.customitem.CustomItemDefinition;
import cn.nukkit.item.customitem.ItemCustom;
import cn.nukkit.network.protocol.types.inventory.creative.CreativeItemCategory;

/**
 * Базовый класс для всех сфер и талисманов.
 * Текстуры берутся из ресурспака ANARCY (item_texture.json).
 */
public abstract class BaseSphereItem extends ItemCustom {

    protected BaseSphereItem(String id, String name, String texture) {
        super(id, name, texture);
    }

    @Override
    public CustomItemDefinition getDefinition() {
        return CustomItemDefinition.simpleBuilder(this, CreativeItemCategory.ITEMS).build();
    }
}
