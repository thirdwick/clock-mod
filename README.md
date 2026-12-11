# Clock

Clock is a client-side Minecraft Forge 1.8.9 mod built around OneConfig. It is designed to work as an informational overlay in Hypixel and other worlds; it does not automate gameplay or send server commands.

## Features

- Local system clock with 12/24-hour and seconds options.
- Start/pause/reset stopwatch and configurable countdown.
- Up to five recurring, editable reminders shown as individually positionable OneConfig HUDs.
- Per-world-session playtime counter and a break reminder that repeats every configured N hours of active session time.
- Configurable alert sound, and OneConfig controls for HUD positioning, scaling, visibility, and appearance.

Each recurring reminder's OneConfig **Enabled** control toggles both its display and alerts. Reminder slots 2-5 start disabled. Starting the stopwatch or countdown automatically shows its HUD.

## Configure

Open the OneConfig menu and select **Clock**. Use **Edit HUD** to independently move and style each display. Stopwatch and countdown controls, reminder intervals/messages, clock format, and break settings are available in the mod configuration.

On upgrade, the config performs a one-time migration that turns off reminder HUDs 2-5 to prevent an unexpectedly cluttered screen; their settings and positions remain saved.

Session time and recurring reminders count only while a world/player is loaded. They reset when leaving the world; the stopwatch and countdown continue through menus for as long as Minecraft remains running.

## Build

Use Java 8 and run `gradlew.bat build` on Windows. The output mod JAR is in `build\libs`.

The development environment downloads Minecraft, Forge, and OneConfig compile dependencies. Install OneConfig for Forge 1.8.9 in the Minecraft instance alongside this mod; the OneConfig launch wrapper is bundled with the mod.
