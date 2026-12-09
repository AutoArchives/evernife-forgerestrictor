---
title: FinalForgeRestrictor - Comandos e permissões
nav: Comandos e permissões
summary: Todos os comandos, a permissão de cada um e um exemplo para copiar.
keywords: [lista de comandos, nó de permissão, /fres, addhand, bypass, ignorar, finalforgerestrictor.command, finalforgerestrictor.bypasss]
related: [restricted-items, config]
---
O comando é `/finalforgerestrictor`. Atalhos: `/fres`, `/forgerestrict`, `/forgerestrictor`.

| Comando | O que faz | Permissão |
|---|---|---|
| [/fres addHand](#fres-addhand) | Põe o item da sua mão numa lista | `finalforgerestrictor.command.addHand`{copy} |
| [/fres list](#fres-list) | Mostra uma lista | `finalforgerestrictor.command.list`{copy} |
| [/fres reload](#fres-reload) | Lê as opções de novo | `finalforgerestrictor.command.reload`{copy} |

## /fres addHand

Põe o item da sua mão em uma das [três listas](wiki:restricted-items).

```
/fres addHand aoe 10
```

**Uso:** `/fres addHand <Whitelist|Ranged|Aoe> [Range] [-exact]`

| Parte | O que faz | Padrão |
|---|---|---|
| `Range` | Quantos blocos o item alcança | 10 para `aoe`, 30 para `ranged` |
| `-exact` | Só esta variante do item, pelo damage value. Vai no fim | Qualquer variante |

Segure um item **novo**: uma ferramenta gasta é salva com o desgaste dela, e aí só a ferramenta com o mesmo desgaste é bloqueada.

> [!WARNING]
> Você usa mais de uma lista? Depois deste comando, abra o `config.yml` e [confira as listas](wiki:restricted-items#confira-as-listas-depois-do-comando). Ele também copia os itens das outras listas para esta.

## /fres list

Mostra os itens de uma lista.

```
/fres list ranged
```

**Uso:** `/fres list <Whitelist|Ranged|Aoe> [Page]`

Ele mostra os primeiros 50 itens. Clique em `[Remove]` para tirar um. Isso só dura até o próximo reinício ou reload: apague também a linha no `config.yml`.

## /fres reload

Lê o `config.yml` e as mensagens de novo, sem reiniciar.

```
/fres reload
```

## Permissão para ignorar as regras

Quem tem esta permissão usa qualquer item em qualquer lugar, como se o plugin não existisse:

```
finalforgerestrictor.bypasss
```

O fim tem mesmo três `s` nesta versão. Dê só à equipe. O seu plugin de proteção continua aplicando as regras dele.
