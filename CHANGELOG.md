# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project follows
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [3.0.1] - 2026-09-24

Rebuilt on EverNifeCore 3.x: the platform-neutral pieces live in a `common` module and the Bukkit
plugin is the `minecraft` module. Contract changes are listed in [CONTRACT-CHANGES.md](CONTRACT-CHANGES.md).

**Requires a server restart** to remove or replace the plugin: the `fres-ignore` WorldGuard flag it
registers cannot be unregistered. `/fres reload` only reloads the config and stays safe.

**Delete `plugins/FinalForgeRestrictor/localization/lang_XX.yml`** before the first start and let the
plugin write it again: a placeholder and the language of six messages changed.

**Two `config.yml` keys follow the plugin names**: `ProtectionIntegration.IridiumSkyBlock` is now
`ProtectionIntegration.IridiumSkyblock` and `ProtectionIntegration.SuperiorSkyBlock` is now
`ProtectionIntegration.SuperiorSkyblock2`. An old key stays in the file and is no longer read; if you
had set it to `false`, set the new key to `false`.

### Changed

- **The bypass permission is `finalforgerestrictor.bypass`**, and the `/fres addHand` flag is declared
  as `--exact` (`-exact` keeps working) - see CONTRACT-CHANGES.md.
- **Commands follow the EverNifeCore 3.x command engine**: an unknown `--x` flag on `/fres addHand` or
  before a subcommand, an out-of-range number, an unknown subcommand and the console running
  `/fres addHand` get the core's answers - see CONTRACT-CHANGES.md.
- **`config.yml` is rewritten on every start and `/fres reload`**: the `Settings` block is read as one
  settings bean, even when nothing is missing; as before, an edited comment above one of its four keys
  or above a `RestrictedItems` list goes back to the plugin's own text. Keys and values read the same; the `DebugMode` block is seeded
  on every start, and an unreadable file is kept as `config.yml.bak` - see CONTRACT-CHANGES.md.
- **`/fres list` pages and the `/fres reload` answer come from EverNifeCore 3.x**: a rule above
  the header, a "Nothing to show here..." line for an empty list, the page bar in the reader's language,
  and the reload message sent to the console too - see CONTRACT-CHANGES.md.
- **Every class moved under `common` or `minecraft`**, the main class is
  `FinalForgeRestrictorBukkitPlugin`, and a `ProtectionHandler` no longer takes a logger - see
  CONTRACT-CHANGES.md for the full list, `FResAPI` included.
- **The messages use `${name}` placeholders.**

### Fixed

- **The bypass permission node is spelled right** (`bypass`, it was `bypasss`).
- **`/fres addHand` writes only the list it adds to.** It used to write every restricted item into
  that list, which filed items under the wrong restriction.
- **`/fres addHand <type> -exact <range>` keeps the range** instead of falling back to the default
  range: the flag no longer takes the range's place.
- **`/fres list` shows every entry of a list**, not only the first 50; items past the 50th could not
  be seen or removed.
- **IridiumSkyblock and SuperiorSkyblock2 get their protection handler.** The plugin looked them up
  as `IridiumSkyBlock` and `SuperiorSkyBlock`, which a case-sensitive plugin lookup (Spigot's) never
  finds, so neither handler loaded.
- **A confiscated inventory comes back even if the plugin is disabled before the restore runs.** The
  restore was cancelled with the plugin and the items were lost without a log line; an offline player's
  items are now logged.
- **Six protection messages are filed under their own language**; English and Portuguese were
  swapped.

### Added

- **Maven Local publication** as `br.com.finalcraft:finalforgerestrictor-minecraft`, with `-sources`
  and `-javadoc` jars.
- **`ProtectionHandler.isInvestigationTool(ItemStack)`**, so each handler names the claim-inspection
  tool the plugin must not confiscate for.

### Removed

- **`FResPlayerData`**, a player-data section that stored nothing.
