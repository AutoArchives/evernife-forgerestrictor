---
title: FinalForgeRestrictor - Comandos e permissões
nav: Comandos e permissões
summary: Todos os comandos, a permissão de cada um e um exemplo para copiar.
keywords: [lista de comandos, nó de permissão, /fres, addhand, bypass, ignorar, finalforgerestrictor.command, finalforgerestrictor.bypass]
related: [restricted-items, config]
---
O comando é `/finalforgerestrictor`. Atalhos: `/fres`, `/forgerestrict`, `/forgerestrictor`.

| Comando | O que faz | Permissão |
|---|---|---|
| [/fres addHand](#fres-addhand) | Põe o item da sua mão numa lista | `finalforgerestrictor.command.addHand`{copy} |
| [/fres list](#fres-list) | Mostra uma lista | `finalforgerestrictor.command.list`{copy} |
| [/fres reload](#fres-reload) | Lê as opções de novo | `finalforgerestrictor.command.reload`{copy} |

## /fres addHand

Põe o item da sua mão em uma das [três listas](wiki:restricted-items), e o salva no `config.yml`.

```
/fres addHand aoe 10
```

**Uso:** `/fres addHand <Whitelist|Ranged|Aoe> [Range] [--exact]`

| Parte | O que faz | Padrão |
|---|---|---|
| `Range` | Quantos blocos o item alcança | 10 para `aoe`, 30 para `ranged` |
| `--exact` | Só esta variante do item, pelo damage value | Qualquer variante |

Segure um item **novo**: uma ferramenta gasta é salva com o desgaste dela, e aí só a ferramenta com o mesmo desgaste é bloqueada.

O item já está numa lista? A resposta avisa, e um `[CliqueAqui]` o muda para a lista nova.

## /fres list

Mostra os itens de uma lista, uma página por vez.

```
/fres list ranged
```

**Uso:** `/fres list <Whitelist|Ranged|Aoe> [Page]`

Clique em `[Remove]` para tirar um. Isso só dura até o próximo reinício ou reload: apague também a linha no `config.yml`.

## /fres reload

Lê o `config.yml` e as mensagens de novo, sem reiniciar.

```
/fres reload
```

## Permissão para ignorar as regras

Quem tem esta permissão usa qualquer item em qualquer lugar, como se o plugin não existisse:

```
finalforgerestrictor.bypass
```

Dê só à equipe. O seu plugin de proteção continua aplicando as regras dele.
