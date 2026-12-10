---
title: FinalForgeRestrictor - Commands and permissions
nav: Commands and permissions
summary: Every command, its permission and an example to copy.
keywords: [command list, permission node, /fres, addhand, bypass, finalforgerestrictor.command, finalforgerestrictor.bypass]
related: [restricted-items, config]
---
The command is `/finalforgerestrictor`. Aliases: `/fres`, `/forgerestrict`, `/forgerestrictor`.

| Command | What it does | Permission |
|---|---|---|
| [/fres addHand](#fres-addhand) | Puts the item in your hand on a list | `finalforgerestrictor.command.addHand`{copy} |
| [/fres list](#fres-list) | Shows a list | `finalforgerestrictor.command.list`{copy} |
| [/fres reload](#fres-reload) | Reads the settings again | `finalforgerestrictor.command.reload`{copy} |

## /fres addHand

Puts the item in your hand on one of the [three lists](wiki:restricted-items), and saves it in `config.yml`.

```
/fres addHand aoe 10
```

**Usage:** `/fres addHand <Whitelist|Ranged|Aoe> [Range] [--exact]`

| Part | What it does | Default |
|---|---|---|
| `Range` | How many blocks the item reaches | 10 for `aoe`, 30 for `ranged` |
| `--exact` | Only this variant of the item, by its damage value | Any variant |

Hold a **new** item: a worn tool is saved with its wear, and then only a tool with the same wear is blocked.

Is the item already on a list? The answer says so, and a `[ClickHere]` moves it to the new list.

## /fres list

Shows the items of one list, a page at a time.

```
/fres list ranged
```

**Usage:** `/fres list <Whitelist|Ranged|Aoe> [Page]`

Click `[Remove]` to take one off. This lasts only until the next restart or reload: delete the line in `config.yml` too.

## /fres reload

Reads `config.yml` and the messages again, without a restart.

```
/fres reload
```

## Permission to ignore the rules

Who has this permission uses any item anywhere, as if the plugin did not exist:

```
finalforgerestrictor.bypass
```

Give it only to the staff. Your protection plugin still applies its own rules.
