# Zenith — Fabric 1.21.11 Gradle project

Проект запускает оригинальный мод **Zenith** (`zenithc.jar`, `WealtiTEAM & KAZAHTEAM`) в dev-окружении Fabric Loom.
Он собирается и запускается командами:

```bash
./gradlew runClient
./gradlew build
```

Требуется **JDK 25** для самого Gradle/Loom (компиляция Minecraft target 21). Путь уже прописан:
`org.gradle.java.home=/usr/lib/jvm/java-25-openjdk` в `gradle.properties`.
Если JDK 25 лежит в другом месте — поправь эту строку.

Результат сборки: `build/libs/zenithdlc-1.0-SNAPSHOT.jar`.

## Что внутри

- `src/main/resources` — ресурсы мода, `fabric.mod.json`, `zenithdlc.mixins.json`, `zenith.accesswidener`, `assets/`, `models/`, `natives/`, `META-INF/jars/` и **оригинальные `.class`** мода (intermediary-имена).
- `src/main/java` — **декомпилированные исходники для чтения/анализа** (Minecraft-ссылки переведены на Yarn-имена). Они **исключены из компиляции**.
- `libs/nested-all` — вложенные jar-зависимости (ViaVersion/ViaBedrock/NetherPathfinder/Reflect/webrtc и т.д.), вынутые из `META-INF/jars`, чтобы Fabric Loader видел их в dev-режиме.
- `decompiled-bundled/` — справочные исходники вложенных jar (ViaFabricPlus, baritone, figura runtime, AltsMod, addon API, player-animation).
- `reference/` — Yarn-версия access widener и identity-маппинг в текстовом виде.
- `deobf-renames.txt` — список выполненных смысловых переименований.
- `mappings-identity.jar` — identity-маппинг `intermediary -> named`, где `named` совпадает с `intermediary`. Он нужен, чтобы dev-рантайм Loom использовал intermediary-имена и мог загрузить оригинальный байткод и вложенные jar без ремапа.

## Почему исходники не компилируются

Мод защищён обфускацией с искажением потока управления (`__avt`/`__aetherealVaultGate` и т.п.). Декомпиляция такого байткода (Vineflower/CFR/Procyon) даёт тысячи артефактов вывода типов:
`Object cannot be converted to ...`, потерянные локальные переменные, обобщения, генерируемые record-методы, конфликты имён после ProGuard и т.д.
Поэтому `sourceSets.main.java` намеренно пуст: `runClient`/`build` используют оригинальные классы из `src/main/resources`, то есть запускается ровно тот мод, что и в профиле Modrinth.

## Восстановление имён

Что сделано:
- все ссылки на Minecraft переведены `intermediary -> Yarn` (классы, методы, поля, дескрипторы, mixin-аннотации);
- имена компонентов record-классов восстановлены из `java.lang.runtime.ObjectMethods` bootstrap-строк (`id;kind;name;...`);
- переименованы ключевые типы мода: `Module`, `ModuleInfo`, `ModuleCategory`, `Setting`, `BooleanSetting`, `NumberSetting`, `ModeSetting`, `ColorSetting`, `KeybindSetting`, `ListSetting`, `StringSetting`, `ButtonSetting`, `GroupSetting`, `Color`, `WardrobeManager`, `WardrobeRepository`, `WardrobeItem`;
- 784 поля настроек переименованы по config-ключам (`module.speed.grim72SlowTimer` → `grim72SlowTimer`, `gui.voice.talkKey` → `talkKey`), полный список в `reference/setting-field-renames.txt`;
- 16 классов событий и 337 методов `@EventTarget` переименованы по смыслу (`PlayerTickEvent` → `onPlayerTick`, `PacketEvent` → `onPacket`, `Render3DEvent` → `onRender3D` и т.д.);
- 90 классов переименованы по коду/строкам/логгерам: `Rotation`, `RotationManager`, 15 rotation-config классов, `WeatherRenderer`, `ItemFilter`, `CloudManager`, `CosmeticsAssets`, API-классы и др. Полный список: `reference/class-renames.txt`;
- ещё 65 полей переименованы через семантические getter/setter-методы (например, getter `getPlayer` → поле `player`);
- восстановлены названия категорий (`COMBAT`, `MOVEMENT`, `MISC`, `RENDER`, `PLAYER`, `THEMES`);
- ключевые слова Java в роли идентификаторов (`do`, `if`) переименованы в `doField`/`ifField`.

Что осталось обфусцированным:
- большая часть имён классов/методов/полей внутри `org/zenith/*` (сотни классов и тысячи методов).
Восстановить их «по смыслу» автоматически нельзя — оригинальных маппингов в jar нет, а ручной реверс такого объёма требует отдельной долгой работы. Для дальнейшего переименования удобно использовать `deobf-renames.txt` как шаблон: после добавления пар «старое -> новое» можно прогнать заменитель по `src/main/java`.

## Примечания

- При запуске `runClient` в консоли могут быть предупреждения о mixin-классах Sodium/Iris и т.п. — этих модов нет в dev-зависимостях; на запуск Zenit-клиента это не влияет.
- В `fabric.mod.json` зафиксирована зависимость `fabric-api 0.141.6+1.21.11`; в проекте используется именно она.
- Для финальной сборки jar лежит в `build/libs/`; он собирается из оригинальных классов и содержит все ресурсы и вложенные jar.