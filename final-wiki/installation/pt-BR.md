---
title: FinalForgeRestrictor - Instalação
nav: Instalação
summary: Coloque dois jars ao lado do seu plugin de proteção e reinicie.
keywords: [instalar, baixar, requisitos, evernifecore, worldguard, griefprevention, plotsquared, factions, skyblock, mohist, arclight, crucible, catserver, dependência, atualizar, 2.0.8, versão do minecraft]
related: [commands, config, troubleshooting]
icon: download
---
## Instalar

1. Coloque o [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) em `plugins/`.
2. Coloque o `FinalForgeRestrictor-3.0.1.jar` em `plugins/`.
3. Tenha pelo menos um dos plugins de proteção abaixo.
4. Reinicie o servidor.

Ele é feito para servidores que rodam mods e plugins juntos, como Crucible, Mohist, Arclight e CatServer. Roda no Minecraft 1.7.10, 1.12.2, 1.16.5 e 1.20.1. Precisa de Java 8 ou mais novo.

> [!WARNING]
> O EverNifeCore 2 não funciona com esta versão. Use um que comece com 3.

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

Falta a linha de um plugin que você tem? Veja [Nada é bloqueado](wiki:troubleshooting#nada-e-bloqueado).

## Atualizar da 2.0.8

A versão 3 precisa do EverNifeCore 3, então todos os plugins que usam o EverNifeCore mudam juntos.

1. Pare o servidor e faça um backup da pasta `plugins/`.
2. Apague o `FinalForgeRestrictor-2.0.8.jar` e o jar do EverNifeCore 2 de `plugins/`.
3. Apague a pasta `plugins/FinalForgeRestrictor/localization/`. Os arquivos antigos guardam as mensagens da 2.0.8.
4. Coloque os dois jars novos em `plugins/` e ligue o servidor.

### O que mudou na versão 3
O seu `config.yml` e as listas dele ficam. Depois de atualizar:

- A permissão para ignorar as regras agora é `finalforgerestrictor.bypass`{copy}, com dois `s`. Dê de novo a quem tinha a antiga.
- Em `ProtectionIntegration`, `IridiumSkyBlock` agora é `IridiumSkyblock` e `SuperiorSkyBlock` agora é `SuperiorSkyblock2`. Tinha posto a antiga em `false`? Ponha a nova em `false`.
- Usou o `/fres addHand` com mais de uma lista? A versão antiga copiava itens para a lista errada. Abra o `config.yml` e deixe cada item só [na lista dele](wiki:restricted-items#as-tres-listas).

Para tirar ou trocar o jar, reinicie sempre o servidor: um reload não basta.
