---
summary: "Free: stops mod items from breaking protected land, on servers that run mods and plugins together."
---
On a server with mods, your protection plugin does not see everything. A mod hammer, wand or explosive crossbow can break what is inside a claim. FinalForgeRestrictor asks your protection plugin **before** the mod acts, and stops the player who has no permission there. Free.

## Uses the protection you already have

It works with WorldGuard, GriefPrevention, GriefPreventionPlus, PlotSquared, FactionsUUID, IridiumSkyblock and SuperiorSkyblock2. The rules stay in them: who can build in a claim keeps using everything there.

## Stops the item, not only the click

Some mods act even when the click is cancelled. So the plugin also takes the inventory of the player away for an instant, and gives it back. The item has nothing to act with.

## Items that hit far or around

A hammer that breaks 10 blocks around, or a staff that shoots 30 blocks away, goes on a list with its range. The player then needs permission in the whole area. See [Restricted items](wiki:restricted-items).

## An area without these rules

In WorldGuard, the `fres-ignore` flag turns the plugin off inside a region. It is useful in an arena.

Every command, permission and setting is in the [documentation](wiki:home).
