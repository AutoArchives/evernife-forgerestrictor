---
title: FinalForgeRestrictor - Troubleshooting
nav: Troubleshooting
summary: Find what you see happening, and how to fix it.
keywords: [error, not working, does not load, item not blocked, inventory disappears, cannot hit mobs, bypass, portuguese messages, faq]
related: [installation, config, restricted-items]
---
## The plugin does not load

EverNifeCore is missing, or it is version 3. This version needs [EverNifeCore 2.0.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4).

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

In this version it is written with three `s`: `finalforgerestrictor.bypasss`{copy}.

## Restricted items changed list after a restart

`/fres addHand` mixed the lists in the file. See [how to fix them](wiki:restricted-items#check-the-lists-after-the-command).

## A removed item came back

`[Remove]` in `/fres list` does not change the file. Delete the line in `config.yml` and run `/fres reload`{copy}.

## Some messages are in the wrong language

In this version, some messages about claims and regions have English and Portuguese swapped. Write them in [your own file](wiki:config#language-and-messages).
