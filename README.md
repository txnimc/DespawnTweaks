# Despawn Tweaks

![banner](banner.png)

Fork of DespawnTweaker, fixing cases where mobs won't be removed.

- **Mobs that pick up an item can still despawn.** In vanilla a zombie that grabs a dropped item stays forever, and
  those mobs pile up. Here it despawns like any other mob and drops what it carries when it does (never an item with
  Curse of Vanishing). A mob with a name tag stays.
- **Mobs from spawners can be kept.** With `allowMobsSpawnedBySpawnersToDespawn = false`, mobs a spawner block made do
  not despawn. `StructuresMods` and `Structures` narrow that down to spawners in the structures of some mods, or in
  some structures.

## Config

`config/despawntweaks-common.toml`

| option | default | |
|---|---|---|
| `allowMobsSpawnedBySpawnersToDespawn` | `true` | off: mobs from spawners stay |
| `enableLetMeDespawnOptimization` | `true` | mobs that picked something up may despawn |
| `allowEquipmentDrops` | `true` | they drop their equipment when they despawn |
| `StructuresMods` | `[]` | mod ids: only spawner mobs in these mods' structures are kept |
| `Structures` | `[]` | structure ids, such as `minecraft:stronghold`: only spawner mobs in these are kept |

## Requirements

| | |
|---|---|
| Minecraft | 26.4.1, 26.1.2, 1.21.1 (Fabric, NeoForge), 1.20.1 (Fabric, Forge) |
| Required | [TxniLib](https://modrinth.com/mod/txnilib) 2.0, Fabric API on Fabric |

Only the server needs it (in single player: your game).

## Building

`./gradlew dist` builds every target into `dist/`.

## License

[LGPL 3.0](LICENSE.md)
