# Nukkit Plugin Template

[![Build](https://github.com/Zapotichnyi06/nukkit-plugin-template/actions/workflows/build.yml/badge.svg)](https://github.com/Zapotichnyi06/nukkit-plugin-template/actions/workflows/build.yml)

A small Java starter for a standalone Nukkit-MOT plugin. Start with one main class and a registered event listener, then add the behavior your server needs.

This starter produces a plugin JAR for an existing Nukkit-MOT server.

## Choose a starter

Use this starter for a small plugin or a single feature. For package folders suited to a larger plugin, see [nukkit-build-template](https://github.com/Zapotichnyi06/nukkit-build-template).

## Requirements

- **JDK 21**. The build requests a Java 21 toolchain.
- The included **Gradle 8.10 wrapper**; a separate Gradle installation is unnecessary.
- Network access to Gradle distribution services, the Gradle Plugin Portal, Maven Central, and the configured Nukkit-MOT Maven repository on the first build.
- A Nukkit-MOT server compatible with the API used by your plugin.

The compile-time API dependency is `cn.nukkit:Nukkit:MOT-SNAPSHOT` from the repository configured in `build.gradle`. It is `compileOnly`: the server supplies the API at runtime. Compatibility with other Nukkit forks or a particular Bedrock version must be checked against the server you deploy to.

## Create your plugin

1. Click **Use this template → Create a new repository**, then clone your new repository. To explore the starter without creating a repository, clone this one directly:

   ```sh
   git clone https://github.com/Zapotichnyi06/nukkit-plugin-template.git
   cd nukkit-plugin-template
   ```

2. Choose a plugin name and a lowercase Java package segment. For example:

   | Placeholder | Example | Where to replace it |
   | --- | --- | --- |
   | `__PLUGIN_NAME__` | `WelcomePlugin` | `build.gradle`, `src/main/resources/plugin.yml`, and Java log messages |
   | `__plugin_name__` | `welcomeplugin` | The Gradle group, Java package/import declarations, and the `main` entry in `plugin.yml` |

3. Rename the package directory as well as replacing text in files:

   ```sh
   mv src/main/java/com/zapotichnyi06/__plugin_name__ \
      src/main/java/com/zapotichnyi06/welcomeplugin
   ```

   If you change the base package `com.zapotichnyi06`, update its directory path, Java declarations/imports, Gradle group, and `plugin.yml` together.

4. Set `rootProject.name` in `settings.gradle`. Review the plugin name, author, description, API version, and version in `src/main/resources/plugin.yml`; keep the descriptor version aligned with `version` in `build.gradle`.
5. Replace the author/contact details in `AUTHOR.md` and the descriptor with your own. Update the README badge and repository links to point to your new repository.
6. Check for remaining source placeholders. If you have ripgrep installed:

   ```sh
   rg '__PLUGIN_NAME__|__plugin_name__' build.gradle settings.gradle src
   ```

   After personalization, this search should produce no matches. The README intentionally documents the original placeholder names.

## Build

On macOS or Linux:

```sh
./gradlew --no-daemon build
```

On Windows PowerShell:

```powershell
.\gradlew.bat --no-daemon build
```

The `build` task also runs `shadowJar`. Find the plugin JAR in `build/libs/`:

```text
build/libs/WelcomePlugin-0.1.0-SNAPSHOT.jar
```

This example assumes the plugin name and version above. Before personalization, the Shadow JAR uses the `__PLUGIN_NAME__` name. Gradle also produces its regular Java JAR, which uses `rootProject.name`; select the plugin-named Shadow JAR when installing.

## Install on your server

1. Build your personalized plugin.
2. Copy the plugin JAR into the `plugins/` directory of your Nukkit-MOT server.
3. Start or restart the server, then check its log for the plugin's enable message.
4. Exercise your added behavior on a test server before deploying it to your players.

## Project layout

```text
src/main/java/com/zapotichnyi06/__plugin_name__/
    Main.java               Plugin entry point
    listeners/              Event listeners; ExampleListener is registered by Main
src/main/resources/
    plugin.yml              Plugin metadata and main-class path
build.gradle                Java toolchain, dependencies, and Shadow JAR
settings.gradle             Gradle project name
AUTHOR.md                   Author/contact details
```

`Main` registers `ExampleListener` during enable. The listener contains an empty `PlayerJoinEvent` handler for your own behavior.

## Add your first feature

After replacing the package placeholders, open `listeners/ExampleListener.java` in your chosen package. Its `onPlayerJoin` method is an empty starting point. For a simple welcome message, replace the method body with:

```java
event.getPlayer().sendMessage("Welcome to the server!");
```

Keep the existing `@EventHandler` annotation and `PlayerJoinEvent` parameter. `Main.onEnable()` already registers this listener, so no second registration is needed for this change.

For another listener, create a class implementing `Listener`, add the relevant annotated event methods, and register an instance from `Main.onEnable()` with the same pattern used for `ExampleListener`. Creating a Java file alone does not register its handlers.

Build the plugin and install the new JAR using the steps above. On your development server, join with a player and look for the welcome message. A successful build alone does not confirm that an event handler runs on the server.

## Continuous integration

[GitHub Actions](https://github.com/Zapotichnyi06/nukkit-plugin-template/actions/workflows/build.yml) builds the plugin on Java 21 for pushes to `main`, pull requests, and manual runs. The workflow uses the checked-in Gradle wrapper and publishes the resulting `build/libs/*.jar` files as a **plugin-jars** artifact retained for seven days.

The workflow requires no repository secrets. It checks compilation and packaging; it does not start a Nukkit-MOT server. The starter currently contains no automated gameplay tests. Dependency repositories must be available, and `MOT-SNAPSHOT` can change upstream.

Plugin resolution uses Maven Central directly and the Gradle Plugin Portal, as declared in `settings.gradle`. This also makes standard transitive plugin dependencies available without relying solely on the portal's Maven Central redirects.

## Troubleshooting

| Problem | Check |
| --- | --- |
| Java 21 toolchain is missing | Install JDK 21 and point `JAVA_HOME` to it. Run `./gradlew --version` to inspect the JVM used by Gradle. |
| The Nukkit dependency cannot be resolved | Check connectivity to the Maven repository in `build.gradle` and whether `MOT-SNAPSHOT` is available. |
| The server cannot load the plugin's main class | Ensure the Java package, package directory, and `main` entry in `plugin.yml` match. |
| `gradlew` is not executable after copying files | On macOS/Linux, run `chmod +x gradlew`, then build again. |

## Author and licensing

Created by [Zapotichnyi06](https://github.com/Zapotichnyi06). See [AUTHOR.md](AUTHOR.md) for contact information.

No open-source license has been selected for this starter. Review reuse terms before distributing a derivative project.
