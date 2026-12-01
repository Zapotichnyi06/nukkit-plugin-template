# Nukkit Plugin Template

A minimal template for a standalone Nukkit plugin.

## Getting Started

1. Rename the project folder.
2. Replace `__PLUGIN_NAME__` with your plugin name in `PascalCase`.
3. Replace `__plugin_name__` with your lowercase package name.
4. Update the `group` in `build.gradle` and the metadata in `plugin.yml` if needed.
5. Add your Telegram username to `AUTHOR.md`.

To find all placeholders, run:

```bash
rg '__[A-Z_]+__|__plugin_name__'
```

## Build

Requires JDK 21.

```bash
./gradlew build
```

The compiled JAR file will be available in `build/libs/`.
