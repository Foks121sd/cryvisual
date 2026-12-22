# CRYVISUAL 1.0.0 — Minecraft 1.21.11 (Fabric)

Готовый модульный Gradle-проект премиального клиентского мода **CRYVISUAL**.
Сгенерирован из интерактивной рабочей станции с вашим текущим конфигом!

## Проверенные версии (актуально для 1.21.11)
- **Minecraft:** 1.21.11 (последняя обфусцированная версия перед 26.1)
- **Fabric Loader:** 0.20.1
- **Fabric API:** 0.141.6+1.21.11
- **Yarn Mappings:** 1.21.11+build.6
- **Fabric Loom:** 1.14 (плагин `fabric-loom`)
- **Java:** JDK 21

## Как получить готовый `cryvisual-1.0.0.jar` БЕЗ лимитов чата

### Способ 1 — Облачная сборка GitHub Actions (рекомендуется, 0 установки JDK!)
1. Создайте бесплатный репозиторий на GitHub и загрузите файлы из этого архива.
2. Откройте вкладку **Actions** -> запустите workflow **Build CRYVISUAL JAR**.
3. Через ~2 минуты скачайте готовый `cryvisual-1.0.0.jar` из раздела **Artifacts**!

### Способ 2 — Локально на Windows (1 клик)
1. Установите JDK 21 (Adoptium Temurin 21).
2. Запустите `build.bat` (скрипт сам скачает Gradle Wrapper и соберёт мод).
3. Готовый JAR появится в: `build/libs/cryvisual-1.0.0.jar`.

## Оптимизация под ваш ПК (i5-9300H / GTX 1050 / 8 GB RAM)
Рекомендуемые аргументы запуска Minecraft (TLauncher / Prism / Modrinth):
`-Xmx4G -Xms2G -XX:+UseG1GC -XX:+UnlockExperimentalVMOptions -XX:G1NewSizePercent=20`

## Установка
Скопируйте `cryvisual-1.0.0.jar` и `fabric-api-0.141.6+1.21.11.jar` в папку `.minecraft/mods`.
Открытие меню в игре: **RIGHT SHIFT** (переназначается в настройках управления).