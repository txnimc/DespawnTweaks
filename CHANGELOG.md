# Changelog

## 2.0.0

- Now for Minecraft 26.3, 26.1.2, 1.21.1 (Fabric, NeoForge) and 1.20.1 (Fabric, Forge), from one source tree.
- Only the server needs the mod: on 1.21.1 the mark on a picked up item is plain custom data now, no longer an item
  component of its own that clients had to know.
- Fabric: only mobs made by a spawner block are kept when `allowMobsSpawnedBySpawnersToDespawn` is off, as on Forge
  and NeoForge (it was every mob that loaded).
- With `StructuresMods` or `Structures` set, kept mobs stay kept after the world is reloaded.
- Needs TxniLib 2.0. Forge Config API Port is no longer needed. The config file is still
  `despawntweaks-common.toml`.

## 1.0.0

- Initial release
