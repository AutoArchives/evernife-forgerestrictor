---
title: FinalForgeRestrictor - Instalação
nav: Instalação
summary: Coloque dois jars ao lado do seu plugin de proteção e reinicie.
keywords: [instalar, baixar, requisitos, evernifecore, worldguard, griefprevention, plotsquared, factions, skyblock, mohist, arclight, crucible, catserver, dependência]
related: [commands, config, troubleshooting]
---
## Instalar

1. Coloque o [EverNifeCore 2.0.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4) em `plugins/`.
2. Coloque o `FinalForgeRestrictor-2.0.8.jar` em `plugins/`.
3. Tenha pelo menos um dos plugins de proteção abaixo.
4. Reinicie o servidor.

Ele é feito para servidores que rodam mods e plugins juntos, como Crucible, Mohist, Arclight e CatServer. Precisa de Java 8 ou mais novo.

> [!WARNING]
> O EverNifeCore 3 não funciona com esta versão. Use um que comece com 2.0.4.

## Plugins de proteção

Ele pergunta a cada um destes que estiver no servidor:

| Plugin | O que é |
|---|---|
| WorldGuard | Regiões |
| GriefPrevention | Claims |
| GriefPreventionPlus | Claims |
| PlotSquared | Plots |
| FactionsUUID | Terreno de facção |
| IridiumSkyblock | Ilhas |
| SuperiorSkyblock2 | Ilhas |

Com mais de um, o jogador precisa da permissão de todos. Sem nenhum, o plugin não protege nada.

## Confira se ele os achou

O console mostra uma linha para cada um quando o servidor liga:

```
 - ProtectionHandler loaded: WorldGuard
```

O IridiumSkyblock e o SuperiorSkyblock2 não são achados em todo servidor com esta versão. Se a linha não aparece, as ilhas não ficam protegidas por ele.
