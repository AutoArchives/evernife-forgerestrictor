---
title: FinalForgeRestrictor - Commands and permissions
nav: Commands and permissions
summary: Every command, its permission and an example to copy.
keywords: [command list, permission node, /fres, addhand, bypass, finalforgerestrictor.command, finalforgerestrictor.bypasss]
related: [restricted-items, config]
---
The command is `/finalforgerestrictor`. Aliases: `/fres`, `/forgerestrict`, `/forgerestrictor`.

| Command | What it does | Permission |
|---|---|---|
| [/fres addHand](#fres-addhand) | Puts the item in your hand on a list | `finalforgerestrictor.command.addHand`{copy} |
| [/fres list](#fres-list) | Shows a list | `finalforgerestrictor.command.list`{copy} |
| [/fres reload](#fres-reload) | Reads the settings again | `finalforgerestrictor.command.reload`{copy} |

## /fres addHand

Puts the item in your hand on one of the [three lists](wiki:restricted-items).

```
/fres addHand aoe 10
```

**Usage:** `/fres addHand <Whitelist|Ranged|Aoe> [Range] [-exact]`

| Part | What it does | Default |
|---|---|---|
| `Range` | How many blocks the item reaches | 10 for `aoe`, 30 for `ranged` |
| `-exact` | Only this variant of the item, by its damage value. It goes at the end | Any variant |

Hold a **new** item: a worn tool is saved with its wear, and then only a tool with the same wear is blocked.

> [!WARNING]
> Do you use more than one list? After this command, open `config.yml` and [check the lists](wiki:restricted-items#check-the-lists-after-the-command). It also copies the items of the other lists to this one.

## /fres list

Shows the items of one list.

```
/fres list ranged
```

**Usage:** `/fres list <Whitelist|Ranged|Aoe> [Page]`

It shows the first 50 items. Click `[Remove]` to take one off. This lasts only until the next restart or reload: delete the line in `config.yml` too.

## /fres reload

Reads `config.yml` and the messages again, without a restart.

```
/fres reload
```

## Permission to ignore the rules

Who has this permission uses any item anywhere, as if the plugin did not exist:

```
finalforgerestrictor.bypasss
```

The end really has three `s` in this version. Give it only to the staff. Your protection plugin still applies its own rules.
