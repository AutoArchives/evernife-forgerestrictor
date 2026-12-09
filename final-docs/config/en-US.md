---
title: FinalForgeRestrictor - config.yml
nav: config.yml
summary: Every setting with its default, and how to turn the plugin off in a region or a world.
keywords: [config.yml, settings, worlds, worldguard flag, fres-ignore, confiscateTicks, ignoreFakePlayers, fake player, machines, debug, language, messages]
related: [restricted-items, commands, troubleshooting]
---
The file is `plugins/FinalForgeRestrictor/config.yml`. After you change it, run `/fres reload`{copy}. The lists of items have [their own page](wiki:restricted-items).

## What is checked

Choose how strict the plugin is.

```yaml
Settings:
  confiscateTicks: 3
  ignoreFakePlayers: true
  ignoreVanillaToVanillaInteractions: true
```

| Setting | Default | What it does |
|---|---|---|
| `confiscateTicks` | `3` | For how long the blocked player is without the inventory. 20 is one second, and `0` never takes it |
| `ignoreFakePlayers` | `true` | Does not block the machines of mods that act as if they were a player |
| `ignoreVanillaToVanillaInteractions` | `true` | Does not check a normal item used on a normal block: your protection plugin already does it |

Leave the last one as `true`, unless your server lets normal items through.

## Worlds

Choose the worlds where the plugin works. `*` means all of them.

```yaml
Settings:
  worlds:
    - world
    - world_nether
```

The default is only `'*'`, with the quotes.

## Turn it off in a region

Let everybody use mod items inside a WorldGuard region, such as an arena:

```
/rg flag arena fres-ignore allow
```

Change `arena` to the name of your region. This only turns off FinalForgeRestrictor: the rules of WorldGuard still apply.

## Protection plugins

Choose which protection plugins are asked. Each one that was found on the server has a line here, and starts as `true`.

```yaml
ProtectionIntegration:
  WorldGuard: true
  GriefPrevention: false
```

The names are `WorldGuard`, `GriefPrevention`, `GriefPreventionPlus`, `PlotSquared`, `Factions`, `IridiumSkyBlock` and `SuperiorSkyBlock`.

## See why something is blocked

Turn on the debug messages in the console:

```yaml
DebugMode:
  enabled: true
  DebugModules:
    ITEM_REGISTRATION: true
    WORLD_GUARD: true
```

| Setting | Default | What it shows |
|---|---|---|
| `enabled` | `false` | Turns the two below on |
| `ITEM_REGISTRATION` | `true` | Each item read from the lists |
| `WORLD_GUARD` | `true` | Each question to WorldGuard, with the region and the answer |

## Language and messages

Change the messages with a command of EverNifeCore:

```
/eclocale set FinalForgeRestrictor MINE
```

This creates `plugins/FinalForgeRestrictor/localization/lang_MINE.yml`. Edit this file and run `/fres reload`{copy}. The permission is `evernifecore.command.fclocale`{copy}.

Do not edit `lang_EN_US.yml` or `lang_PT_BR.yml`: the plugin writes them back.
