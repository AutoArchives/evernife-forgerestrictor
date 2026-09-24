# FinalForgeRestrictor - contract changes, 2.1.0 -> 3.0.1

Status: pending review (the owner replaces it with "approved <date>"). Anything not listed is unchanged.

| Surface | Before | After | Why |
|---|---|---|---|
| Permission | `finalforgerestrictor.bypasss` | `finalforgerestrictor.bypass` | typo in the node; no alias, so a server granting the old node grants the new one again |
| Command flag | `/fres addHand <type> [Range] -exact` | `/fres addHand <type> [Range] --exact` | 2.x read the flag by hand; 3.x declares it, and the engine refuses `-exact` as unknown |
| Message placeholder | `%item_name%` in the "item already restricted" message | `${item_name}` | EverNifeCore 3.x placeholder syntax; a customized `lang_XX.yml` entry must be rewritten |
| Messages | 6 handler messages (WorldGuard 2, GriefPrevention, GriefPreventionPlus, Factions, PlotSquared) stored the Portuguese text under `EN_US` and the English under `PT_BR` | each text under its own language, bytes unchanged | bug |
| Locale file | entries under the 2.x layout of `lang_XX.yml` | entries under the EverNifeCore 3.x layout; 2.x entries are not read | core 3.x locale storage |
| Command output | `/fres list` shows at most 50 entries per list | shows every entry | 2.x cut the list at the PageViewer default; items past 50 could not be seen or removed |
| Config write | `/fres addHand` wrote every restricted item of every list into the list that grew | writes only that list | bug; lists already mixed by it stay mixed until edited |
| Main class | `br.com.finalcraft.finalforgerestrictor.FinalForgeRestrictor` (`instance`, `getLog()`) | `br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin` (`get()`, `get().getLog()`) | EverNifeCore 3.x bootstrap |
| API | `br.com.finalcraft.finalforgerestrictor.api.FResAPI` | `br.com.finalcraft.finalforgerestrictor.minecraft.api.FResAPI`, same two `confiscateInventory` methods | Bukkit module package |
| API | `confiscation.ConfiscationManager`, `config.data.ConfiscatedInventory` | `minecraft.confiscation.ConfiscationManager`, `minecraft.confiscation.ConfiscatedInventory` | Bukkit module package; the confiscated inventory is state, not config |
| API | `protectionhandler.ProtectionHandler(ECLogger, IDebugModule)` with `getLog()` | `minecraft.protectionhandler.ProtectionHandler(IDebugModule)`, no `getLog()`; new `isInvestigationTool(ItemStack)`, `false` by default | the logger belongs to the plugin; each handler names its own claim-inspection tool |
| API | `protectionhandler.ProtectionPlugins.initialize()`, field `PlotSquared` typed `ProtectionHandler` | `minecraft.protectionhandler.ProtectionPlugins.initialize(ECPluginData)`, `PlotSquared` typed `PlotSquaredHandler`, new `uninstall()` | 3.x lifecycle; PlotSquared no longer needs its own module |
| API | `protectionhandler.integration.*Handler(ECLogger, IDebugModule)` | `minecraft.protectionhandler.integration.*Handler(IDebugModule)` | same as `ProtectionHandler` |
| API | `PermissionNodes`, `config.restricteditem.RestrictionType` | `common.PermissionNodes`, `common.restricteditem.RestrictionType` | platform-neutral module |
| API | `config.ConfigManager`, `config.settings.FFResSettings`, `config.restricteditem.RestrictedItem`, `logging.FFRDebugModule`, `integration.worldguard.*`, `command.*`, `listener.PlayerListener` | same names under `minecraft.` | Bukkit module package |
| API | `config.playerdata.FResPlayerData` (a player-data section with no fields) | removed | stored nothing and nothing referenced it |
| Artifact | shaded jar only, not published | `br.com.finalcraft:finalforgerestrictor-minecraft:3.0.1` in Maven Local, with `-sources` and `-javadoc` jars | lets another plugin compile against it by coordinate |

Unchanged: `depend: [EverNifeCore]`, `softdepend` (same seven, same order), the command and its
aliases (`/finalforgerestrictor`, `/forgerestrictor`, `/forgerestrict`, `/fres`), the subcommands
`addHand`/`list`/`reload`, the three command permissions (`finalforgerestrictor.command.addHand`,
`.list`, `.reload`), the config keys (`Settings.confiscateTicks`, `Settings.ignoreFakePlayers`,
`Settings.ignoreVanillaToVanillaInteractions`, `Settings.worlds`, `RestrictedItems.<Whitelist|Ranged|AoE>`,
`ProtectionIntegration.<plugin>`) and the item format in the lists, the WorldGuard flag `fres-ignore`,
the `ProtectionHandler` checks (`canBuild`, `canAccess`, `canUse`, `canOpenContainer`, `canInteract`,
`canAttack`, `canProjectileHit`, `canUseAoE`), a protection plugin getting a handler only when it is
enabled, and a handler's `@FCLocale` messages loaded into the plugin that ships it. No placeholders
and no events, before or after.
