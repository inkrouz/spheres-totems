package ru.inkrouz.spherestotems;

/**
 * Характеристики предмета (атрибуты, не эффекты).
 */
public record ItemStats(
        double attack,          // Сила
        double defense,         // Броня (0..1)
        double health,          // Здоровье
        double speed,           // Скорость
        double kbResistance,    // Сопр. отбросу (0..1)
        double critChance,      // Шанс крита (0..1)
        double lifesteal,       // Вампиризм (0..1)
        double fireAspect,      // Огненный урон (сек.)
        double regen            // Регенерация (HP/сек.)
) {
}
