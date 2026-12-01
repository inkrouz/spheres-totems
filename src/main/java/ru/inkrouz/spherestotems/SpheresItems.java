package ru.inkrouz.spherestotems;

import java.util.HashMap;
import java.util.Map;

/**
 * Регистрация всех кастомных предметов из ресурспака ANARCY.
 * Каждый предмет — отдельный вложенный класс (нужен no-arg конструктор
 * для {@link cn.nukkit.registry.ItemRegistry#registerCustom}).
 *
 * <p>Дефолтные характеристики заданы прямо здесь (и показываются в лоре).
 * Конфиг config.yml может их переопределять.
 */
public final class SpheresItems {

    private SpheresItems() {
    }

    /**
     * Дефолтные характеристики всех предметов (id -> характеристики).
     */
    public static Map<String, ItemStats> defaults() {
        Map<String, ItemStats> map = new HashMap<>();
        map.put("sphere:iaso1", Iaso1.STATS);
        map.put("sphere:abanta3", Abanta3.STATS);
        map.put("sphere:filona4", Filona4.STATS);
        map.put("sphere:epilona6", Epilona6.STATS);
        map.put("sphere:afina9", Afina9.STATS);
        map.put("sphere:dragon11", Dragon11.STATS);
        map.put("sphere:apalona13", Apalona13.STATS);
        map.put("sphere:fantom15", Fantom15.STATS);
        map.put("sphere:astr18", Astr18.STATS);
        map.put("sphere:erida", Erida.STATS);
        map.put("sphere:chaosa", Chaosa.STATS);
        map.put("talisman:totem_1", Totem1.STATS);
        map.put("talisman:totem_2", Totem2.STATS);
        map.put("talisman:totem_3", Totem3.STATS);
        map.put("talisman:totem_4", Totem4.STATS);
        map.put("talisman:totem_5", Totem5.STATS);
        map.put("talisman:totem_6", Totem6.STATS);
        map.put("talisman:totem_7", Totem7.STATS);
        map.put("talisman:totem_8", Totem8.STATS);
        return map;
    }

    // ================= Сферы =================

    public static final class Iaso1 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(7, 0.10, 6, 0.02, 0.30);

        public Iaso1() {
            super("sphere:iaso1", "Сфера Иасо", "iaso1");
            applyLore(STATS);
        }
    }

    public static final class Abanta3 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(5, 0.15, 8, 0, 0.40);

        public Abanta3() {
            super("sphere:abanta3", "Сфера Абанты", "abanta3");
            applyLore(STATS);
        }
    }

    public static final class Filona4 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(6, 0.08, 4, 0.04, 0.20);

        public Filona4() {
            super("sphere:filona4", "Сфера Филоны", "filona4");
            applyLore(STATS);
        }
    }

    public static final class Epilona6 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(8, 0.05, 2, 0.03, 0.20);

        public Epilona6() {
            super("sphere:epilona6", "Сфера Эпилоны", "epilona6");
            applyLore(STATS);
        }
    }

    public static final class Afina9 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(4, 0.20, 10, 0, 0.50);

        public Afina9() {
            super("sphere:afina9", "Сфера Афины", "afina9");
            applyLore(STATS);
        }
    }

    public static final class Dragon11 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(10, 0.10, 6, 0.01, 0.40);

        public Dragon11() {
            super("sphere:dragon11", "Сфера Дракона", "dragon11");
            applyLore(STATS);
        }
    }

    public static final class Apalona13 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(9, 0.12, 5, 0.02, 0.30);

        public Apalona13() {
            super("sphere:apalona13", "Сфера Апалоны", "apalona13");
            applyLore(STATS);
        }
    }

    public static final class Fantom15 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(3, 0.25, 12, 0, 0.60);

        public Fantom15() {
            super("sphere:fantom15", "Сфера Фантома", "fantom15");
            applyLore(STATS);
        }
    }

    public static final class Astr18 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(12, 0.08, 4, 0.02, 0.30);

        public Astr18() {
            super("sphere:astr18", "Сфера Астры", "astr18");
            applyLore(STATS);
        }
    }

    public static final class Erida extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(5, 0.10, 6, 0.03, 0.30);

        public Erida() {
            super("sphere:erida", "Сфера Эриды", "texture_erida");
            applyLore(STATS);
        }
    }

    public static final class Chaosa extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(11, 0.06, 3, 0.04, 0.20);

        public Chaosa() {
            super("sphere:chaosa", "Сфера Хаоса", "chaosa");
            applyLore(STATS);
        }
    }

    // ================= Талисманы =================

    public static final class Totem1 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(0, 0.05, 6, 0.01, 0.20);

        public Totem1() {
            super("talisman:totem_1", "Талисман I", "totem_1");
            applyLore(STATS);
        }
    }

    public static final class Totem2 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(3, 0, 0, 0.03, 0);

        public Totem2() {
            super("talisman:totem_2", "Талисман II", "totem_2");
            applyLore(STATS);
        }
    }

    public static final class Totem3 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(0, 0.15, 4, 0, 0.30);

        public Totem3() {
            super("talisman:totem_3", "Талисман III", "totem_3");
            applyLore(STATS);
        }
    }

    public static final class Totem4 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(5, 0.05, 0, 0, 0.20);

        public Totem4() {
            super("talisman:totem_4", "Талисман IV", "totem_4");
            applyLore(STATS);
        }
    }

    public static final class Totem5 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(0, 0.08, 10, 0, 0.40);

        public Totem5() {
            super("talisman:totem_5", "Талисман V", "totem_5");
            applyLore(STATS);
        }
    }

    public static final class Totem6 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(2, 0, 0, 0.05, 0);

        public Totem6() {
            super("talisman:totem_6", "Талисман VI", "totem_6");
            applyLore(STATS);
        }
    }

    public static final class Totem7 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(0, 0.20, 8, 0, 0.50);

        public Totem7() {
            super("talisman:totem_7", "Талисман VII", "totem_7");
            applyLore(STATS);
        }
    }

    public static final class Totem8 extends BaseSphereItem {
        public static final ItemStats STATS = new ItemStats(7, 0, 4, 0.01, 0.30);

        public Totem8() {
            super("talisman:totem_8", "Талисман VIII", "totem_8");
            applyLore(STATS);
        }
    }
}
