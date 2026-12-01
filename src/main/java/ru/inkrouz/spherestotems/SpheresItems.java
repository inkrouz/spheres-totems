package ru.inkrouz.spherestotems;

/**
 * Регистрация всех кастомных предметов из ресурспака ANARCY.
 * Каждый предмет — отдельный вложенный класс (нужен no-arg конструктор
 * для {@link cn.nukkit.registry.ItemRegistry#registerCustom}).
 */
public final class SpheresItems {

    private SpheresItems() {
    }

    // ================= Сферы =================

    public static final class Iaso1 extends BaseSphereItem {
        public Iaso1() { super("sphere:iaso1", "Сфера Иасо", "iaso1"); }
    }

    public static final class Abanta3 extends BaseSphereItem {
        public Abanta3() { super("sphere:abanta3", "Сфера Абанты", "abanta3"); }
    }

    public static final class Filona4 extends BaseSphereItem {
        public Filona4() { super("sphere:filona4", "Сфера Филоны", "filona4"); }
    }

    public static final class Epilona6 extends BaseSphereItem {
        public Epilona6() { super("sphere:epilona6", "Сфера Эпилоны", "epilona6"); }
    }

    public static final class Afina9 extends BaseSphereItem {
        public Afina9() { super("sphere:afina9", "Сфера Афины", "afina9"); }
    }

    public static final class Dragon11 extends BaseSphereItem {
        public Dragon11() { super("sphere:dragon11", "Сфера Дракона", "dragon11"); }
    }

    public static final class Apalona13 extends BaseSphereItem {
        public Apalona13() { super("sphere:apalona13", "Сфера Апалоны", "apalona13"); }
    }

    public static final class Fantom15 extends BaseSphereItem {
        public Fantom15() { super("sphere:fantom15", "Сфера Фантома", "fantom15"); }
    }

    public static final class Astr18 extends BaseSphereItem {
        public Astr18() { super("sphere:astr18", "Сфера Астры", "astr18"); }
    }

    public static final class Erida extends BaseSphereItem {
        public Erida() { super("sphere:erida", "Сфера Эриды", "texture_erida"); }
    }

    public static final class Chaosa extends BaseSphereItem {
        public Chaosa() { super("sphere:chaosa", "Сфера Хаоса", "chaosa"); }
    }

    // ================= Талисманы =================

    public static final class Totem1 extends BaseSphereItem {
        public Totem1() { super("talisman:totem_1", "Талисман I", "totem_1"); }
    }

    public static final class Totem2 extends BaseSphereItem {
        public Totem2() { super("talisman:totem_2", "Талисман II", "totem_2"); }
    }

    public static final class Totem3 extends BaseSphereItem {
        public Totem3() { super("talisman:totem_3", "Талисман III", "totem_3"); }
    }

    public static final class Totem4 extends BaseSphereItem {
        public Totem4() { super("talisman:totem_4", "Талисман IV", "totem_4"); }
    }

    public static final class Totem5 extends BaseSphereItem {
        public Totem5() { super("talisman:totem_5", "Талисман V", "totem_5"); }
    }

    public static final class Totem6 extends BaseSphereItem {
        public Totem6() { super("talisman:totem_6", "Талисман VI", "totem_6"); }
    }

    public static final class Totem7 extends BaseSphereItem {
        public Totem7() { super("talisman:totem_7", "Талисман VII", "totem_7"); }
    }

    public static final class Totem8 extends BaseSphereItem {
        public Totem8() { super("talisman:totem_8", "Талисман VIII", "totem_8"); }
    }
}
