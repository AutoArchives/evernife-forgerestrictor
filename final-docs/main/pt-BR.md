---
summary: "Gratuito: impede que itens de mod destruam terreno protegido, em servidores que rodam mods e plugins juntos."
---
Num servidor com mods, o seu plugin de proteção não vê tudo. Um martelo, uma varinha ou uma besta explosiva de mod pode quebrar o que está dentro de um claim. O FinalForgeRestrictor pergunta ao seu plugin de proteção **antes** de o mod agir, e para o jogador que não tem permissão ali. Gratuito.

## Usa a proteção que você já tem

Ele funciona com WorldGuard, GriefPrevention, GriefPreventionPlus, PlotSquared, FactionsUUID, IridiumSkyblock e SuperiorSkyblock2. As regras continuam neles: quem pode construir num claim segue usando tudo lá.

## Para o item, não só o clique

Alguns mods agem mesmo com o clique cancelado. Por isso o plugin também tira o inventário do jogador por um instante, e devolve. O item fica sem ter com o que agir.

## Itens que acertam longe ou em volta

Um martelo que quebra 10 blocos em volta, ou um cajado que atira a 30 blocos, vai para uma lista com o alcance dele. O jogador então precisa de permissão na área inteira. Veja [Itens restritos](wiki:restricted-items).

## Uma área sem essas regras

No WorldGuard, a flag `fres-ignore` desliga o plugin dentro de uma região. É útil numa arena.

Todos os comandos, permissões e opções estão na [documentação](wiki:home).
