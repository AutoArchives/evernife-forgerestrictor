# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project follows
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [3.0.1] - 2026-09-24

Rebuilt on EverNifeCore 3.x: the platform-neutral pieces live in a `common` module and the Bukkit
plugin is the `minecraft` module. Contract changes are listed in [CONTRACT-CHANGES.md](CONTRACT-CHANGES.md).

**Requires a server restart** to remove or replace the plugin: the `fres-ignore` WorldGuard flag it
registers cannot be unregistered. `/fres reload` only reloads the config and stays safe.

### Changed

- **The `-exact` flag of `/fres addHand` is now `--exact`**, and the bypass permission is
  `finalforgerestrictor.bypass` - see CONTRACT-CHANGES.md.
- **Every class moved under `common` or `minecraft`**, the main class is
  `FinalForgeRestrictorBukkitPlugin`, and a `ProtectionHandler` no longer takes a logger - see
  CONTRACT-CHANGES.md for the full list, `FResAPI` included.
- **The messages use `${name}` placeholders** and the EverNifeCore 3.x locale layout; customized
  `lang_XX.yml` entries must be carried over by hand.

### Fixed

- **The bypass permission node is spelled right** (`bypass`, it was `bypasss`).
- **`/fres addHand` writes only the list it adds to.** It used to write every restricted item into
  that list, which filed items under the wrong restriction.
- **`/fres list` shows every entry of a list**, not only the first 50; items past the 50th could not
  be seen or removed.
- **Six protection messages are filed under their own language**; English and Portuguese were
  swapped.
- **A reload drops the handlers of protection plugins that are gone**, instead of keeping the ones of
  the previous run.

### Added

- **Maven Local publication** as `br.com.finalcraft:finalforgerestrictor-minecraft`, with `-sources`
  and `-javadoc` jars.
- **`ProtectionHandler.isInvestigationTool(ItemStack)`**, so each handler names the claim-inspection
  tool the plugin must not confiscate for.

### Removed

- **`FResPlayerData`**, a player-data section that stored nothing.
- **Lombok** from the build.
