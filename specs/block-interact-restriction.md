# Block interact restriction list

Status: proposed improvement. Not implemented.

## Why

The 2.x code base carried a fourth restriction list, `BLOCK_INTERACT` ("BlockInteract"), commented out
in both `RestrictionType` and the settings loader. Its config comment described the intent:

> Blocks that the player should not be able to interact! Not even with their bare hands! Like some
> machines or applied systems! This will also prevent the player from interacting with the block's
> inventory!

It never shipped enabled, so no server depends on it; this spec keeps the idea instead of losing it.

## Behavior

- `RestrictionType` gains `BLOCK_INTERACT("BlockInteract", 0)`; `/fres addHand blockinteract` and
  `/fres list blockinteract` work like the other lists (the held item is the block to restrict).
- `config.yml` gains `RestrictedItems.BlockInteract`, next to `Whitelist`/`Ranged`/`AoE`, seeded
  empty with the comment above.
- In `PlayerListener.onPlayerInteractBlock`, a clicked block on the `BLOCK_INTERACT` list is checked
  against every enabled protection handler with `canInteract(player, block.getLocation())` - bare
  hand included. A handler that answers `false` denies the interaction (`setUseInteractedBlock(DENY)`,
  `setUseItemInHand(DENY)`, cancelled) and the inventory is confiscated, as for containers today.
- Everything that already skips the check still skips it: `PHYSICAL` actions, a block on the
  `Whitelist`, fake players when `ignoreFakePlayers` is on, disabled worlds, and
  `finalforgerestrictor.bypass`.

## Acceptance criteria

- [ ] `/fres addHand blockinteract` adds the held block to the new list in `config.yml`, under its own
      key only (the other lists unchanged).
- [ ] With WorldGuard, right-clicking a listed block inside a region where the player lacks
      `interact`, with an empty hand, is denied and the inventory is confiscated for
      `confiscateTicks`.
- [ ] The same click outside any region, or by a player with `finalforgerestrictor.bypass`, goes
      through untouched.
- [ ] A block on both the `Whitelist` and `BlockInteract` lists is refused at load with the existing
      "already restricted" warning, as for any duplicate.
- [ ] A 3.0.1 `config.yml` without the new key boots and gains it seeded empty.
