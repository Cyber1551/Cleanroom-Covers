# Cleanroom Covers (GTCEu Modern addon)

[![MCVersion](https://img.shields.io/badge/Available%20for-MC%201.20.1%20-informational)](https://www.curseforge.com/minecraft/mc-mods/cleanroom-covers) [![License](https://img.shields.io/badge/License-LGPLv3-orange.svg?style=flat-square)](LICENSE)
---

## About

A 1.20.1 [GregTech: CEu Modern](https://www.curseforge.com/minecraft/mc-mods/gregtechceu-modern) addon that adds two covers for granting cleanroom access to single-block machines, plus a third when [Phoenix Gregic Additions](https://www.curseforge.com/minecraft/mc-mods/phoenix-gregic-additons) is installed.

See [Releases](https://github.com/Cyber1551/Cleanroom-Covers/releases) for the compiled jars.

## Features

Introduces two covers (three with Phoenix Gregic Additions) that grant a **single-block machine** cleanroom access...no multiblock cleanroom required.

|                                                                        | Cover                                    | Grants              |
|------------------------------------------------------------------------|------------------------------------------|---------------------|
| <img src="img/cleanroom_cover.png" width="32" align="middle"/>         | **Cleanroom Cover**                      | `CLEANROOM`         |
| <img src="img/sterile_cleanroom_cover.png" width="32" align="middle"/> | **Sterile Cleanroom Cover**              | `STERILE_CLEANROOM` |
| <img src="img/blazing_cleanroom_cover.png" width="32" align="middle"/> | **Blazing Cleanroom Cover** *(optional)* | `BLAZING_CLEANROOM` |

- **Single-block only:** covers can't be attached to multiblock controllers or parts.
- **One per machine (configurable):** by default a machine accepts a single cleanroom cover. `maxCoversPerMachine` (1-3) in the server config `cleanroomcovers-server.toml` raises the limit; a machine never takes two covers of the same type, and each cover uses a face.
- **Stacks with real cleanrooms:** if the machine is also inside an actual cleanroom, *both* the room's type and the cover's type apply (e.g. a machine in a regular cleanroom with a Sterile cover satisfies recipes needing `CLEANROOM` **and** `STERILE_CLEANROOM`).

### Optional integration: Phoenix Gregic Additions

When [Phoenix Gregic Additions](https://www.curseforge.com/minecraft/mc-mods/phoenix-gregic-additons) is installed, a **Blazing Cleanroom Cover** is added that grants that mod's `BLAZING_CLEANROOM`. Without it, the cover, its recipe and its creative-tab entry don't exist.

If a modpack disables that mod's blazing cleanroom (both its Blazing Filter Casing and its blazing maintenance hatch), the cover still exists but does nothing.

## Usage

Hold a cover and right-click the face of a single-block machine to attach it. The machine immediately counts as being in a cleanroom of the cover's type for recipe purposes. Remove it with a crowbar like any other cover.

## Recipe

#### Cleanroom Cover
![Cleanroom Cover recipe](img/regular_recipe.png)

#### Sterile Cleanroom Cover
![Sterile Cleanroom Cover recipe](img/sterile_recipe.png)

## Requirements

- Minecraft **1.20.1** (Forge)
- [GregTech CEu Modern](https://www.curseforge.com/minecraft/mc-mods/gregtechceu-modern)
- *Optional:* [Phoenix Gregic Additions](https://www.curseforge.com/minecraft/mc-mods/phoenix-gregic-additons) (adds the Blazing Cleanroom Cover)

## License

Licensed under [LGPL-3.0](LICENSE), matching GregTech CEu Modern.
