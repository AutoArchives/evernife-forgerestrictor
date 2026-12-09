---
title: FinalForgeRestrictor - Installation
nav: Installation
summary: Put two jars next to your protection plugin and restart.
keywords: [install, download, requirements, evernifecore, worldguard, griefprevention, plotsquared, factions, skyblock, mohist, arclight, crucible, catserver, dependency]
related: [commands, config, troubleshooting]
---
## Install

1. Put [EverNifeCore 2.0.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4) in `plugins/`.
2. Put `FinalForgeRestrictor-2.0.8.jar` in `plugins/`.
3. Have at least one of the protection plugins below.
4. Restart the server.

It is made for servers that run mods and plugins together, such as Crucible, Mohist, Arclight and CatServer. It needs Java 8 or newer.

> [!WARNING]
> EverNifeCore 3 does not work with this version. Use one that starts with 2.0.4.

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

IridiumSkyblock and SuperiorSkyblock2 are not found on every server with this version. If the line is missing, the islands are not protected by it.
