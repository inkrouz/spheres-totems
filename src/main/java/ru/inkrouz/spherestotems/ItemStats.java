package ru.inkrouz.spherestotems;

/**
 * Характеристики предмета (не эффекты).
 */
public record ItemStats(
        double attack,
        double defense,
        double health,
        double speed,
        double kbResistance
) {
}
