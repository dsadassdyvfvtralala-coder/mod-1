# 🎣💣 Dynamite Rod Mod — Minecraft 1.20.1 Forge

## Что делает мод
Добавляет удочку **«Удочка Апокалипсиса»**, которая при нажатии ПКМ вызывает
с неба **25 динамитов в виде круга** (24 по периметру + 1 в центре),
падающих прямо на игрока.

- 🔴 **Нельзя скрафтить** — только `/give`
- ✨ Имеет эффект зачарования (блестит)
- 💥 TNT появляются на высоте +50 блоков от игрока и взрываются через 3 секунды
- 🔊 Воспроизводится звук поджига TNT

---

## Как получить предмет в игре

```
/give @p dynamiterod:dynamite_rod
```

---

## Как собрать мод

### Требования
- **Java 17** (обязательно)
- **Forge MDK 1.20.1-47.2.0**

### Шаги сборки

1. Скачай [Forge MDK](https://maven.minecraftforge.net/net/minecraftforge/forge/1.20.1-47.2.0/forge-1.20.1-47.2.0-mdk.zip)
2. Распакуй MDK в папку
3. **Скопируй содержимое этого проекта** (папку `src/` и файлы `build.gradle`, `settings.gradle`, `gradle.properties`) поверх распакованного MDK — замени файлы при запросе
4. Открой терминал в папке MDK и выполни:

```bash
# Windows
gradlew.bat build

# Linux / macOS
./gradlew build
```

5. Готовый `.jar` будет в папке `build/libs/`
6. Скопируй `dynamiterod-1.0.0.jar` в папку `.minecraft/mods/`

---

## Структура проекта

```
src/main/java/com/dynamiterod/mod/
├── DynamiteRodMod.java          ← Точка входа мода
├── item/
│   ├── ModItems.java            ← Регистрация предметов
│   └── DynamiteRodItem.java     ← Логика удочки (TNT-круг)
└── event/
    └── RecipeRemoveEvent.java   ← Запрет крафта

src/main/resources/
├── META-INF/mods.toml           ← Метаданные мода
├── assets/dynamiterod/
│   ├── models/item/dynamite_rod.json
│   ├── lang/ru_ru.json
│   └── lang/en_us.json
└── pack.mcmeta
```

---

## Настройка (редактировать в DynamiteRodItem.java)

| Константа | Значение | Описание |
|-----------|----------|----------|
| `TNT_COUNT` | 24 | Количество TNT по кругу |
| `CIRCLE_RADIUS` | 8.0 | Радиус круга (блоков) |
| `SPAWN_HEIGHT` | 50.0 | Высота спавна над игроком |
| `FUSE_TICKS` | 60 | Задержка взрыва (тиков, 60 = 3 сек) |

---

## Текстура

Мод использует стандартную модель `handheld_rod` (как обычная удочка).
Чтобы добавить свою текстуру — положи PNG размером **16×16** в:
```
src/main/resources/assets/dynamiterod/textures/item/dynamite_rod.png
```
