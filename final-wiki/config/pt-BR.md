---
title: FinalForgeRestrictor - config.yml
nav: config.yml
summary: Todas as opções com o padrão de cada uma, e como desligar o plugin numa região ou num mundo.
keywords: [config.yml, opções, configuração, mundos, flag do worldguard, fres-ignore, confiscateTicks, ignoreFakePlayers, fake player, máquinas, debug, idioma, mensagens]
related: [restricted-items, commands, troubleshooting]
icon: gear
---
O arquivo é `plugins/FinalForgeRestrictor/config.yml`. Depois de mudar, rode `/fres reload`{copy}. As listas de itens têm [página própria](wiki:restricted-items).

## O que é conferido

Escolha o quanto o plugin é rígido.

```yaml
Settings:
  confiscateTicks: 3
  ignoreFakePlayers: true
  ignoreVanillaToVanillaInteractions: true
```

| Opção | Padrão | O que faz |
|---|---|---|
| `confiscateTicks` | `3` | Por quanto tempo o jogador bloqueado fica sem o inventário. 20 é um segundo, e `0` nunca o tira |
| `ignoreFakePlayers` | `true` | Não bloqueia as máquinas de mod que agem como se fossem um jogador |
| `ignoreVanillaToVanillaInteractions` | `true` | Não confere um item normal usado num bloco normal: o seu plugin de proteção já faz isso |

Deixe a última em `true`, a não ser que o seu servidor deixe passar itens normais.

## Mundos

Escolha os mundos em que o plugin funciona. `*` quer dizer todos.

```yaml
Settings:
  worlds:
    - world
    - world_nether
```

O padrão é só `'*'`, com as aspas.

## Desligar numa região

Deixe todo mundo usar itens de mod dentro de uma região do WorldGuard, como uma arena:

```
/rg flag arena fres-ignore allow
```

Troque `arena` pelo nome da sua região. Isso desliga só o FinalForgeRestrictor: as regras do WorldGuard continuam valendo.

## Plugins de proteção

Escolha a quais plugins de proteção ele pergunta. Cada um que foi achado no servidor tem uma linha aqui, e começa em `true`.

```yaml
ProtectionIntegration:
  WorldGuard: true
  GriefPrevention: false
```

Os nomes são `WorldGuard`, `GriefPrevention`, `GriefPreventionPlus`, `PlotSquared`, `Factions`, `IridiumSkyblock` e `SuperiorSkyblock2`.

## Ver por que algo é bloqueado

Ligue as mensagens de debug no console:

```yaml
DebugMode:
  enabled: true
  DebugModules:
    ITEM_REGISTRATION: true
    WORLD_GUARD: true
```

| Opção | Padrão | O que mostra |
|---|---|---|
| `enabled` | `false` | Liga as linhas de baixo |
| `ITEM_REGISTRATION` | `true` | Cada item lido das listas |
| `WORLD_GUARD` | `true` | Cada pergunta ao WorldGuard, com a região e a resposta |
| `PLOT_SQUARED` | `true` | Cada pergunta ao PlotSquared, com o plot e a resposta |
| `FACTIONS` | `true` | Cada pergunta ao FactionsUUID, com a facção e a resposta |

Os outros plugins de proteção também têm uma linha, mas ainda não escrevem nada.

## Idioma e mensagens

Mude o plugin para português com um comando do EverNifeCore:

```
/eclocale set FinalForgeRestrictor PT_BR
```

A permissão é `evernifecore.command.fclocale`{copy}. `EN_US` volta para o inglês.

### Escrever as suas mensagens
Para escrever as suas mensagens, escolha um nome novo:

```
/eclocale set FinalForgeRestrictor MINE
```

Isso cria `plugins/FinalForgeRestrictor/localization/lang_MINE.yml`, em inglês. Edite esse arquivo e rode `/fres reload`{copy}. Não edite `lang_EN_US.yml` nem `lang_PT_BR.yml`: o plugin os escreve de volta.

As partes que mudam são escritas como `${item_name}`. Mantenha-as no seu texto.
