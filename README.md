# Nukkit Plugin Template

Минимальный шаблон самостоятельного плагина для Nukkit.

## Перед началом

1. Переименуйте папку проекта.
2. Замените `__PLUGIN_NAME__` на имя плагина в формате `PascalCase`.
3. Замените `__plugin_name__` на имя пакета в нижнем регистре.
4. При необходимости обновите `group` в `build.gradle` и данные в `plugin.yml`.
5. Укажите Telegram в `AUTHOR.md`.

Команда для поиска плейсхолдеров:

```bash
rg '__[A-Z_]+__|__plugin_name__'
```

## Сборка

Требуется JDK 21.

```bash
./gradlew build
```

Готовый JAR появится в `build/libs/`.

