---
title: FinalForgeRestrictor - Restricted items
nav: Restricted items
summary: Three lists say which items hit an area, which hit from far away, and which are always allowed.
keywords: [hammer, staff, wand, crossbow, aoe, ranged, whitelist, range, RestrictedItems, item list, allow item, block item]
related: [commands, config, troubleshooting]
---
A mod item that is on no list is already checked at the clicked block. Use the lists for the items that reach beyond it, and for what you want to allow.

## The three lists

They are in `plugins/FinalForgeRestrictor/config.yml`. After you change them, run `/fres reload`{copy}.

```yaml
RestrictedItems:
  Whitelist:
    - SOMEMOD_WRENCH
  Ranged:
    - 30 | SOMEMOD_STAFF
  AoE:
    - 10 | SOMEMOD_HAMMER
    - 5 | SOMEMOD_MACHINE:3
```

The number before `|` is the range in blocks. `:3` at the end is the damage value: only that variant is on the list. Without it, all of them are.

An item can be on one list only. If it is on two, the order is `Whitelist`, `Ranged`, `AoE`, and the console warns about the other.

## Find the name of an item

Hold the item and put it on the list with the command:

```
/fres addHand aoe 10
```

The answer shows the name, ready for the file: `(+) [AoE]: 10 | SOMEMOD_HAMMER`.

## Check the lists after the command

`/fres addHand` writes the items of **all** the lists in the list you chose. If nobody fixes the file, an item of `AoE` can become allowed everywhere after a restart.

Open `config.yml`, leave each item only in its own list, and run `/fres reload`{copy}. If you use a single list, there is nothing to fix.

## Items that hit an area

Hammers that break around, horns, and anything that acts in a circle go on `AoE`. The player needs permission in the whole area around, and not only in the clicked block. When a claim is too close, the item does not work.

Use the real reach of the item as the range. A bigger number blocks players who are only near a claim.

## Items that hit from far away

Staffs, wands and explosive crossbows go on `Ranged`. When the player uses the item in the air, the plugin looks for the block in front, up to that range. Then it checks the permission there.

If the player aims at the sky, there is no block to find, and the check is done where the player stands.

## Allow an item or a block

A block on `Whitelist` can be clicked by everybody, with any item that is not on `AoE`. Use it for a block that everybody should open.

An item on `Whitelist` is not checked, as a wrench that only shows information. To use it on a block, the player still needs permission to open containers in that claim. If that is the case, put the block on the list too.

The rules of your protection plugin still apply.
