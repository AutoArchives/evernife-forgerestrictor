---
title: FinalForgeRestrictor - Solução de problemas
nav: Solução de problemas
summary: Ache o que está acontecendo, e como resolver.
keywords: [erro, não funciona, não carrega, item não bloqueado, inventário some, não consegue bater em mob, bypass, mensagens em inglês, perguntas]
related: [installation, config, restricted-items]
---
## O plugin não carrega

Falta o EverNifeCore, ou ele é a versão 3. Esta versão precisa do [EverNifeCore 2.0.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4).

## Nada é bloqueado

Procure a linha `ProtectionHandler loaded` no console, depois que o servidor liga.

- "There are no suported protection plugins installed/enabled!": instale um dos [plugins de proteção](wiki:installation#plugins-de-protecao).
- A linha está lá: confira se o mundo está em [Mundos](wiki:config#mundos), e teste com um jogador que não é da equipe.

## Um item de mod ainda destrói claims

Ele alcança além do bloco clicado. Ponha-o na [lista](wiki:restricted-items) `AoE` ou `Ranged`, com o alcance dele.

## Um item ou bloco devia funcionar e é bloqueado

Ponha-o na [Whitelist](wiki:restricted-items#liberar-um-item-ou-um-bloco): o item, o bloco, ou os dois. Para saber quem o bloqueia, ligue as [mensagens de debug](wiki:config#ver-por-que-algo-e-bloqueado).

## O inventário do jogador some e volta

É assim que o plugin para os mods que ignoram um clique cancelado. Dura 3 ticks. Para nunca tirar, ponha `confiscateTicks` em `0`, mas alguns itens de mod podem passar.

## Os jogadores não conseguem bater em mobs, com o GriefPrevention

Acontece nos mundos em que o GriefPrevention está com as regras de PvP desligadas. Ponha `GriefPrevention: false` em [Plugins de proteção](wiki:config#plugins-de-protecao). Os itens de mod deixam então de ser conferidos nesses claims.

## A permissão de bypass não funciona

Nesta versão ela se escreve com três `s`: `finalforgerestrictor.bypasss`{copy}.

## Os itens restritos mudaram de lista depois de um reinício

O `/fres addHand` misturou as listas no arquivo. Veja [como arrumar](wiki:restricted-items#confira-as-listas-depois-do-comando).

## Um item removido voltou

O `[Remove]` do `/fres list` não muda o arquivo. Apague a linha no `config.yml` e rode `/fres reload`{copy}.

## Algumas mensagens estão no idioma errado

Nesta versão, algumas mensagens sobre claims e regiões estão com o inglês e o português trocados. Escreva-as no [seu próprio arquivo](wiki:config#idioma-e-mensagens).
