# SpheresTotems

Плагин для сервера **Lumi** (Bedrock, форк Nukkit) — даёт **характеристики** (атрибуты)
сферам и талисманам из ресурспака **ANARCY** (`SFERI_totems_colors_v1.0.17.mcpack`).

> Это атрибуты, а **не** эффекты зелий: бонусы работают, пока предмет в руке,
> и откатываются при смене/выбросе.
>
> Характеристики также показываются прямо на предмете в лоре (+/−).

## Характеристики

| Параметр | Что делает |
| --- | --- |
| `attack` | дополнительный урон, когда предмет в руке |
| `defense` | доля поглощаемого урона (0.0–1.0) |
| `health` | бонус к максимальному здоровью |
| `speed` | бонус к скорости передвижения |
| `kb_resistance` | сопротивление отбросу (0.0–1.0) |

Все значения настраиваются в `src/main/resources/config.yml`.

## Предметы

- **Сферы:** `sphere:iaso1`, `sphere:abanta3`, `sphere:filona4`, `sphere:epilona6`,
  `sphere:afina9`, `sphere:dragon11`, `sphere:apalona13`, `sphere:fantom15`,
  `sphere:astr18`, `sphere:erida`, `sphere:chaosa`
- **Талисманы:** `talisman:totem_1` … `talisman:totem_8`

Текстуры берутся из ресурспака ANARCY (совпадают с `textures/item_texture.json`).

## Сборка

Требуется **Java 21** и **Gradle**.

```bash
gradle build
```

Готовый плагин: `build/libs/SpheresTotems-1.0.0.jar`.

> **Автосборка (CI):** `.github/workflows/build.yml` собирает `.jar` через GitHub Actions
> при каждом пуше в `main` (и по запросу) и кладёт его в артефакты воркфлоу.

## Установка

1. Положите `.jar` в папку `plugins/` сервера Lumi.
2. Установите ресурспак ANARCY на клиентах (для текстур).
3. Перезапустите сервер. Плагин сам зарегистрирует предметы и применит характеристики.
4. Выдайте предмет, например: `/give <ник> sphere:iaso1 1`.

## Как это работает

- Предметы регистрируются через `Registries.ITEM.registerCustom(...)`.
- При смене предмета в руке (`PlayerItemHeldEvent`) применяются бонусы:
  - здоровье — `Player#setMaxHealth`;
  - скорость — `EntityMovementSpeedModifier`;
  - урон/защита/отброс — через события урона.
- При смене на другой предмет или выходе — бонусы откатываются.

## Зависимости

- Lumi API (`com.koshakmine:Lumi:1.6.4`) — `compileOnly`.
