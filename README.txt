Visuals Mod: каркас (Шаг 1)

ВАЖНО: в zip нет gradlew и gradle.properties, их создаёт генератор.

1. Открой https://fabricmc.net/develop/template/
   Minecraft 1.21.11, Mappings: Mojang, включи "Split client and common sources".
   Скачай архив и распакуй.
2. Скопируй содержимое этого zip поверх распакованного проекта:
   - build.gradle  (заменить)
   - src/client/   (добавить)
   Папку src/main/ из шаблона можно удалить вместе с примерами (mixins, ExampleMod),
   если IDEA ругается на отсутствие их классов, либо оставить пустую src/main/java.
3. В gradle.properties проверь, что есть: mod_version, maven_group,
   archives_base_name, minecraft_version, loader_version, fabric_version, loom_version.
4. Открой проект в IntelliJ IDEA (JDK 21) и запусти:
   ./gradlew build
   ./gradlew runClient
5. Готовый jar: build/libs/ (файл без -sources).

Пакет com.you.visuals замени на свой (и в fabric.mod.json тоже).

GitHub (без локальной установки)
1. Создай репозиторий на github.com и загрузи туда проект из шаблона
   (обязательно вместе с gradlew, gradle/wrapper/ и gradle.properties) + файлы из этого zip.
2. Файл .github/workflows/build.yml уже здесь: после каждого push вкладка Actions
   соберёт мод, jar будет внизу страницы запуска в разделе Artifacts (visualsmod-jar).
3. Ошибки сборки видны в логе запуска, скидывай их мне.
