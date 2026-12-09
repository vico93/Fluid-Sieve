# Fluid Sieve: Rewoven
A remake of CheaterCode's [Fluid Sieve](https://github.com/CheaterCodes/FluidSieve) for Minecraft Java Edition 26.4 with Fabric.

## WARNING
This is a **vibe-coded** update of the mod for my own purposes. If you hate AI and/or fear for the security and stability of it, please don't (try to) use that. And if you have interest to contribute to minimize the possible slop, feel free to ask on issues or do a PR.

## Overview
Introduces two new blocks: String Sieve and Dense String Sieve. These can be placed on top of any solid block, or a hopper, and generates items. Unlike the original mod, the sieves are not block entities and depend on random ticks to generate items.

If the block beneath them has an inventory the items are added to it, otherwise they spawn into the world.

## Changing Generated Items
All generated items are drawn from loot tables that are of the type `fluid_sieve:sieve`.

The sieve looks up `data/<fluid namespace>/loot_table/sieve/<fluid name>.json`. The built-in `data/minecraft/loot_table/sieve/water.json` selects a table for each sieve using `minecraft:match_block`. To change just the String Sieve's water loot, override `data/fluid_sieve/loot_table/sieve/string_sieve/water.json` in your data pack; use `dense_sieve` for the Dense String Sieve.

Currently this mod can only handle loot for the `minecraft:empty` and `minecraft:water` fluids, but work is planned for the future to allow it to work more like the original.

### Available Loot Context Parameters
The `fluid_sieve:sieve` loot context type has the following parameters available to it:
- Block State
    - Allows use of the `minecraft:match_block` predicate
- Origin: The position of the sieve
    - Allows use of the `location_check` predicate
- Tool: An empty item stack (the sieve does not use a tool)
- `this` entity: A random entity within the sieve, when one is present
    - Allows use of the `entity_properties` predicate
    - Allows use of the `entity_scores` predicate

## Roadmap
- Allow fluids to flow through the block (Waiting for [Towlette](https://github.com/Virtuoel/Towelette) to update to 1.21)
- Implement a few more sieve types
