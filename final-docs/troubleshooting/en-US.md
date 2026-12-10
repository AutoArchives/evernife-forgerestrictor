---
title: FinalForgeRestrictor - Troubleshooting
nav: Troubleshooting
summary: Find what you see happening, and how to fix it.
keywords: [error, not working, does not load, item not blocked, inventory disappears, cannot hit mobs, bypass, already restricted, faq]
related: [installation, config, restricted-items]
---
## The plugin does not load

EverNifeCore is missing, or it is version 2. This version needs [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72).

## Nothing is blocked

Look for the line `ProtectionHandler loaded` in the console, after the server starts.

- "There are no suported protection plugins installed/enabled!": install one of the [protection plugins](wiki:installation#protection-plugins).
- The line is there: check that the world is in [Worlds](wiki:config#worlds), and test with a player who is not staff.

## One mod item still breaks claims

It reaches beyond the clicked block. Put it on the `AoE` or `Ranged` [list](wiki:restricted-items), with its range.

## An item or block should work and is blocked

Put it on the [Whitelist](wiki:restricted-items#allow-an-item-or-a-block): the item, the block, or both. To learn who blocks it, turn on the [debug messages](wiki:config#see-why-something-is-blocked).

## The inventory of the player disappears and comes back

This is how the plugin stops mods that ignore a cancelled click. It lasts 3 ticks. To never take it, set `confiscateTicks` to `0`, but some mod items may go through.

## Players cannot hit mobs, with GriefPrevention

It happens in the worlds where GriefPrevention has PvP rules turned off. Set `GriefPrevention: false` in [Protection plugins](wiki:config#protection-plugins). The mod items are then not checked in these claims.

## The bypass permission does not work

It is written with two `s`: `finalforgerestrictor.bypass`{copy}. Version 2.0.8 used three, and that one no longer works.

## A removed item came back

`[Remove]` in `/fres list` does not change the file. Delete the line in `config.yml` and run `/fres reload`{copy}.

## The console warns that an item is already restricted

The same item is on two lists. Only the first one counts, in this order: `Whitelist`, `Ranged`, `AoE`. Leave it on [one list](wiki:restricted-items#the-three-lists) and run `/fres reload`{copy}.
