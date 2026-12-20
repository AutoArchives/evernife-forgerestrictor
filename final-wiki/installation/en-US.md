---
title: FinalForgeRestrictor - Installation
nav: Installation
summary: Put two jars next to your protection plugin and restart.
keywords: [install, download, requirements, evernifecore, worldguard, griefprevention, plotsquared, factions, skyblock, mohist, arclight, crucible, catserver, dependency, update, upgrade, 2.0.8, minecraft version]
related: [commands, config, troubleshooting]
icon: download
---
## Install

1. Put [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) in `plugins/`.
2. Put `FinalForgeRestrictor-3.0.1.jar` in `plugins/`.
3. Have at least one of the protection plugins below.
4. Restart the server.

It is made for servers that run mods and plugins together, such as Crucible, Mohist, Arclight and CatServer. It runs on Minecraft 1.7.10, 1.12.2, 1.16.5 and 1.20.1. It needs Java 8 or newer.

> [!WARNING]
> EverNifeCore 2 does not work with this version. Use one that starts with 3.

## Protection plugins

It asks each one of these that is on the server:

| Plugin | What it is |
|---|---|
| WorldGuard | Regions |
| GriefPrevention | Claims |
| GriefPreventionPlus | Claims |
| PlotSquared | Plots |
| FactionsUUID | Faction land |
| IridiumSkyblock | Islands |
| SuperiorSkyblock2 | Islands |

With more than one, the player needs the permission of all of them. Without any, the plugin protects nothing.

## Check that it found them

The console shows a line for each one when the server starts:

```
 - ProtectionHandler loaded: WorldGuard
```

No line for a plugin you have? See [Nothing is blocked](wiki:troubleshooting#nothing-is-blocked).

## Update from 2.0.8

Version 3 needs EverNifeCore 3, so every plugin that uses EverNifeCore changes together.

1. Stop the server and make a backup of the `plugins/` folder.
2. Delete `FinalForgeRestrictor-2.0.8.jar` and the jar of EverNifeCore 2 from `plugins/`.
3. Delete the folder `plugins/FinalForgeRestrictor/localization/`. The old files keep the messages of 2.0.8.
4. Put the two new jars in `plugins/` and start the server.

### What changed in version 3
Your `config.yml` and its lists stay. After the update:

- The permission to ignore the rules is now `finalforgerestrictor.bypass`{copy}, with two `s`. Give it again to whoever had the old one.
- In `ProtectionIntegration`, `IridiumSkyBlock` is now `IridiumSkyblock` and `SuperiorSkyBlock` is now `SuperiorSkyblock2`. Had you set the old one to `false`? Set the new one to `false`.
- Used `/fres addHand` with more than one list? The old version copied items to the wrong list. Open `config.yml` and leave each item only in [its own list](wiki:restricted-items#the-three-lists).

To remove or replace the jar, always restart the server: a reload is not enough.
