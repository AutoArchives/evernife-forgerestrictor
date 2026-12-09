---
title: FinalForgeRestrictor - Itens restritos
nav: Itens restritos
summary: Três listas dizem quais itens atingem uma área, quais atingem de longe e quais são sempre liberados.
keywords: [martelo, cajado, varinha, besta, aoe, ranged, whitelist, alcance, RestrictedItems, lista de itens, liberar item, bloquear item]
related: [commands, config, troubleshooting]
---
Um item de mod que não está em nenhuma lista já é conferido no bloco em que o jogador clica. Use as listas para os itens que alcançam além dele, e para o que você quer liberar.

## As três listas

Elas ficam em `plugins/FinalForgeRestrictor/config.yml`. Depois de mudar, rode `/fres reload`{copy}.

```yaml
RestrictedItems:
  Whitelist:
    - SOMEMOD_WRENCH
  Ranged:
    - 30 | SOMEMOD_STAFF
  AoE:
    - 10 | SOMEMOD_HAMMER
    - 5 | SOMEMOD_MACHINE:3
```

O número antes do `|` é o alcance em blocos. `:3` no fim é o damage value: só aquela variante está na lista. Sem ele, todas estão.

Um item só pode estar em uma lista. Se está em duas, a ordem é `Whitelist`, `Ranged`, `AoE`, e o console avisa sobre a outra.

## Achar o nome de um item

Segure o item e ponha-o na lista com o comando:

```
/fres addHand aoe 10
```

A resposta mostra o nome, pronto para o arquivo: `(+) [AoE]: 10 | SOMEMOD_HAMMER`.

## Confira as listas depois do comando

O `/fres addHand` escreve os itens de **todas** as listas na lista que você escolheu. Se ninguém arruma o arquivo, um item de `AoE` pode virar liberado em todo lugar depois de um reinício.

Abra o `config.yml`, deixe cada item só na lista dele, e rode `/fres reload`{copy}. Se você usa uma lista só, não há o que arrumar.

## Itens que atingem uma área

Martelos que quebram em volta, chifres, e tudo que age em círculo vão para `AoE`. O jogador precisa de permissão na área inteira em volta, e não só no bloco clicado. Quando um claim está perto demais, o item não funciona.

Use como alcance o que o item alcança de verdade. Um número maior bloqueia jogadores que só estão perto de um claim.

## Itens que atingem de longe

Cajados, varinhas e bestas explosivas vão para `Ranged`. Quando o jogador usa o item no ar, o plugin procura o bloco à frente, até esse alcance. Aí confere a permissão lá.

Se o jogador mira no céu, não há bloco para achar, e a conferência é feita onde o jogador está.

## Liberar um item ou um bloco

Um bloco na `Whitelist` pode ser clicado por todos, com qualquer item que não esteja em `AoE`. Use para um bloco que todos devem abrir.

Um item na `Whitelist` não é conferido, como uma chave que só mostra informação. Para usá-lo num bloco, o jogador ainda precisa de permissão para abrir baús naquele claim. Se for o caso, ponha o bloco na lista também.

As regras do seu plugin de proteção continuam valendo.
