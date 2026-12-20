---
title: FinalForgeRestrictor - Solução de problemas
nav: Solução de problemas
summary: Ache o que está acontecendo, e como resolver.
keywords: [erro, não funciona, não carrega, item não bloqueado, inventário some, bypass, já está restrito, perguntas]
related: [installation, config, restricted-items]
icon: help
---
## O plugin não carrega

Falta o EverNifeCore, ou ele é a versão 2. Esta versão precisa do [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72).

## Nada é bloqueado

Procure a linha `ProtectionHandler loaded` no console, depois que o servidor liga.

- "There are no supported protection plugins installed/enabled!": instale um dos [plugins de proteção](wiki:installation#plugins-de-protecao).
- A linha está lá: confira se o mundo está em [Mundos](wiki:config#mundos), e teste com um jogador que não é da equipe.

## Um item de mod ainda destrói claims

Ele alcança além do bloco clicado. Ponha-o na [lista](wiki:restricted-items) `AoE` ou `Ranged`, com o alcance dele.

## Um item ou bloco devia funcionar e é bloqueado

Ponha-o na [Whitelist](wiki:restricted-items#liberar-um-item-ou-um-bloco): o item, o bloco, ou os dois. Para saber quem o bloqueia, ligue as [mensagens de debug](wiki:config#ver-por-que-algo-e-bloqueado).

## O inventário do jogador some e volta

É assim que o plugin para os mods que ignoram um clique cancelado. Dura 3 ticks. Para nunca tirar, ponha `confiscateTicks` em `0`, mas alguns itens de mod podem passar.

## A permissão de bypass não funciona

Ela se escreve com dois `s`: `finalforgerestrictor.bypass`{copy}. A versão 2.0.8 usava três, e essa não funciona mais.

## O console avisa que um item já está restrito

O mesmo item está em duas listas. Só a primeira vale, nesta ordem: `Whitelist`, `Ranged`, `AoE`. Deixe-o em [uma lista](wiki:restricted-items#as-tres-listas) e rode `/fres reload`{copy}.
