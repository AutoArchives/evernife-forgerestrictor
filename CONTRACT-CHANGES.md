# FinalForgeRestrictor - contract changes, 2.1.0 -> 3.0.1

Status: pending review (the owner replaces it with "approved <date>"). Anything not listed is unchanged.

"Before" cites the 2.1.0 source (`finalforgerestrictor/src/main/java/br/com/finalcraft/finalforgerestrictor/`,
shortened to `2.x/`) or the EverNifeCore 2.0.4.4 command engine it ran on.

| Surface | Before | After | Why |
|---|---|---|---|
| Permission | `finalforgerestrictor.bypasss` (`2.x/PermissionNodes.java:5`) | `finalforgerestrictor.bypass` | typo in the node; no alias, so a server granting the old node grants the new one again |
| Command flag | `/fres addHand <type> [Range] -exact`, read by hand with `getFlag("-exact")`, any case (`2.x/command/CMDForgeRestrict.java:75`); `--exact` was not read | declared as `--exact`; the engine matches a declared flag without its dashes and without case, so `-exact`, `--exact` and `-EXACT` all set it | 3.x declares the flag, so it shows on the usage line and in the help |
| Command flag | `/fres addHand aoe -exact 5`: the range slot read `-exact`, found no number and fell back to the default range; the `5` was ignored | the flag is taken out first, so the range is `5` | 3.x extracts flags before reading positional arguments |
| Command flag | any other `-x` token was a plain word (2.0.4.4 only split flags out when the command asked for one, after the arguments were read): in the `<type>` slot it was refused as an unknown type, in `[Range]`/`[Page]` it was ignored as a non-number, anywhere else it was never read | refused before the command runs. `/fres addHand` answers "Unknown flag [-x]! Available flags: --exact" (`UNKNOWN_FLAG`, no mention of `--`); `/fres list` and `/fres reload`, which declare no flag, answer "The flag [-x] means nothing here - write -- before it to keep it as plain text" (`UNKNOWN_FLAG_NO_LIST`). `--exact=value` answers `FLAG_TAKES_NO_VALUE`, `--exact` twice answers `FLAG_REPEATED`, and a flag before the subcommand (`/fres -x addHand`) answers `FLAG_BEFORE_PATH` | EverNifeCore 3.x reads a token as a flag when it starts with `-` and the character after the dashes is not a digit (`MultiArgumentos.isFlagMarker`); negative numbers still reach `[Range]` and `[Page]` |
| Command argument | `[Range]` and `[Page]` above the `int` range were clamped to `2147483647` (2.0.4.4 `ArgParserNumber`) | refused with "The inserted value (...) must be lower than [2147483647]!" | EverNifeCore 3.x number parser refuses a value its type cannot hold |
| Command message | `/fres addHand` from the console: "Only players can use this command!." (2.0.4.4 `FCBukkitUtil.java:128`) | "Only a player can use this - it needs somebody standing in the world." | the command takes an EverNifeCore `FPlayer`; the core answers |
| Command message | unknown subcommand (`/fres foo`): "Parameters error, please use /fres help" (2.0.4.4 `FCDefaultExecutor`) | "Unknown subcommand [foo]! Available: ..." listing the subcommands the sender may use | EverNifeCore 3.x command engine |
| Command message | an exception inside a subcommand was rethrown, so the server printed its own generic error to the sender | the sender gets "Something went wrong running this command - it has been reported to the server log." and the stack trace goes to the log | EverNifeCore 3.x command engine |
| Command output | `/fres list` shows at most 50 entries per list (2.0.4.4 `PageViewer` `lineEnd = 50`; 2.x never set it) | shows every entry | items past the 50th could not be seen or removed |
| Config write | `/fres addHand` wrote every restricted item of every list into the list that grew (`2.x/config/settings/FFResSettings.java:156-162`) | writes only that list | bug; lists already mixed by it stay mixed until edited |
| Message placeholder | `%item_name%` in `CMDForgeRestrict.THIS_ITEM_IS_ALREADY_RESTRICTED` (`2.x/command/CMDForgeRestrict.java:33-34`) | `${item_name}` | EverNifeCore 3.x placeholder syntax |
| Messages | 6 handler messages (WorldGuard 2, GriefPrevention, GriefPreventionPlus, Factions, PlotSquared) stored the Portuguese text under `EN_US` and the English under `PT_BR` | each text under its own language, bytes unchanged | bug |
| Locale file | `plugins/FinalForgeRestrictor/localization/lang_XX.yml` written by EverNifeCore 2.x | same path, written by EverNifeCore 3.x; an installed file is not imported | a placeholder and the language of six messages changed: delete the `lang_XX.yml` files and let the plugin write them again |
| Console log | enable ended with the plugin's own last line | EverNifeCore adds `FinalForgeRestrictor successfully enabled!` after the enable hooks | EverNifeCore 3.x bootstrap |
| Console log | debug lines prefixed `[Debug (NAME) ] ` (2.0.4.4 `ECLogger.debugModule`) | `[Debug (NAME)] ` | EverNifeCore 3.x `IDebugModule.debug` |
| Public API | `FinalForgeRestrictor extends JavaPlugin`, `static instance`, `static getLog()`, `onEnable()`, `onReload()` (`2.x/FinalForgeRestrictor.java:18-52`) | `minecraft.FinalForgeRestrictorBukkitPlugin extends ECBukkitPlugin`, `static get()`, `get().getLog()`, the EverNifeCore lifecycle hooks | EverNifeCore 3.x bootstrap |
| Public API | `api.FResAPI` | `minecraft.api.FResAPI`, same two `confiscateInventory` methods | Bukkit module package |
| Public API | `confiscation.ConfiscationManager`, `config.data.ConfiscatedInventory` | `minecraft.confiscation.ConfiscationManager`, `minecraft.confiscation.ConfiscatedInventory` | Bukkit module package; the confiscated inventory is state, not config |
| Public API | `protectionhandler.ProtectionHandler(ECLogger, IDebugModule)` with `getLog()` (`modules/common/.../ProtectionHandler.java:27-34`) | `minecraft.protectionhandler.ProtectionHandler(IDebugModule)`, no `getLog()`; new `isInvestigationTool(ItemStack)`, `false` by default, overridden by the GriefPrevention and GriefPreventionPlus handlers | the logger belongs to the plugin; each handler names its own claim-inspection tool |
| Public API | `protectionhandler.ProtectionPlugins.initialize()`, field `PlotSquared` typed `ProtectionHandler` | `minecraft.protectionhandler.ProtectionPlugins.initialize(ECPluginData)`, `PlotSquared` typed `PlotSquaredHandler`, new `uninstall()` | 3.x lifecycle; PlotSquared no longer needs its own module |
| Public API | `protectionhandler.integration.*Handler(ECLogger, IDebugModule)` | `minecraft.protectionhandler.integration.*Handler(IDebugModule)` | same as `ProtectionHandler` |
| Public API | `FactionsHandler.FactionNearChunk.getChunkPos()` returns `evernifecore.minecraft.vector.ChunkPos`; `WorldGuardHandler.getRegions(...)` (protected) returns `evernifecore.protection.worldguard.adapter.FCRegionResultSet` | `evernifecore.math.game.vector.chunkpos.ChunkPos`; `evernifecore.minecraft.protection.worldguard.adapter.FCRegionResultSet` | the EverNifeCore 3.x types |
| Public API | `config.ConfigManager.initialize(JavaPlugin)`, `getMainConfig()` returning the EverNifeCore 2.x `Config` (`2.x/config/ConfigManager.java:16`) | `minecraft.config.ConfigManager.initialize(ECPluginData)`, `getMainConfig()` returning the EveryConfig `Config`, new `shutdown()` | 3.x config API |
| Public API | `command.CommandRegisterer.registerCommands(JavaPlugin)`; `CMDForgeRestrict.addHand(Player, ItemStack, RestrictionType, Integer, MultiArgumentos)`, `list(CommandSender, ...)`, `reload(CommandSender)` | `minecraft.command.CommandRegisterer.registerCommands(ECPluginData)`; `addHand(FPlayer, ItemStack, RestrictionType, Integer, Boolean exact)`, `list(FCommandSender, ...)`, `reload(FCommandSender)` | 3.x command API; the flag is a declared parameter |
| Public API | `logging.FFRDebugModule` with `getPlugin()` and its own `getName()`/`getLog()` (`2.x/logging/FFRDebugModule.java:36-58`) | `minecraft.logging.FFRDebugModule` with `getPluginData()`; `getName()`/`getLog()` are the EverNifeCore 3.x `IDebugModule` defaults | 3.x debug module API |
| Public API | `PermissionNodes`, `config.restricteditem.RestrictionType` | `common.PermissionNodes`, `common.restricteditem.RestrictionType` | platform-neutral module |
| Public API | `config.settings.FFResSettings`, `config.restricteditem.RestrictedItem`, `integration.worldguard.*`, `listener.PlayerListener` | same names under `minecraft.` | Bukkit module package |
| Public API | `config.playerdata.FResPlayerData` (a player-data section with no fields) | removed | stored nothing and nothing referenced it |
| Artifact | shaded jar only, not published | `br.com.finalcraft:finalforgerestrictor-minecraft:3.0.1` in Maven Local: the shaded jar (it carries `common`), `-sources` and `-javadoc` jars covering both modules, a POM without dependencies | lets another plugin compile against it by coordinate |

Unchanged: `depend: [EverNifeCore]`, `softdepend` (same seven, same order), no `permissions:` block in
`plugin.yml` before or after, the command and its aliases (`/finalforgerestrictor`, `/forgerestrictor`,
`/forgerestrict`, `/fres`), the subcommands `addHand`/`list`/`reload`, the three command permissions
(`finalforgerestrictor.command.addHand`, `.list`, `.reload`), the config keys (`Settings.confiscateTicks`,
`Settings.ignoreFakePlayers`, `Settings.ignoreVanillaToVanillaInteractions`, `Settings.worlds`,
`RestrictedItems.<Whitelist|Ranged|AoE>`, `ProtectionIntegration.<plugin>`, the core's `DebugMode` block)
with their defaults, the item format in the lists and the `config.yml` path, the WorldGuard flag
`fres-ignore`, the `ProtectionHandler` checks (`canBuild`, `canAccess`, `canUse`, `canOpenContainer`,
`canInteract`, `canAttack`, `canProjectileHit`, `canUseAoE`), a protection plugin getting a handler only
when Bukkit reports it enabled (asked through EverNifeCore's platform, which delegates to
`PluginManager.isPluginEnabled`), a handler's `@FCLocale` messages loaded into the plugin that ships it,
the confiscation (sync, restored after `confiscateTicks` ticks), the locale keys (the same 8
`<Class>.<FIELD>` pairs), the text of every message, the core's "holding an item" and reload messages, and
every console line the plugin prints itself (`Registering Commands...`, `Loading Configuration...`,
`Initializing ProtectionHandlers...`, ` - ProtectionHandler loaded: <plugin>`,
`[<list>] Loaded <n> restricted item(s)!` and the warnings). No placeholders and no events, before or after.
