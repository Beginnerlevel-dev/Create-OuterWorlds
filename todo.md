# Create: Outer Worlds — Development Roadmap (NeoForge 1.21.1)

## Phase 1: Kinetic Shatter Test & Core Tags
- [ ] Set up NeoForge 1.21.1 mod workspace with Create dependency
- [ ] Create `#create_outer_worlds:warp_shielded` block tag (`data/create_outer_worlds/tags/block/warp_shielded.json`)
  - [ ] Add vanilla heavy blocks (Iron Block, Gold Block, Diamond Block, Netherite Block, Obsidian, Crying Obsidian, Copper Blocks)
  - [ ] Add Create blocks (Andesite Casing, Brass Casing, Copper Casing, Railway Casing, Zinc Block, Brass Block, Industrial Iron Block)
  - [ ] Add custom mod blocks (`zinc_infused_wood`, `celestial_drive`, `shatter_test_block`)
- [ ] Add **Zinc-Infused Wood** block (item, blockstate, model, loot table, and tag entry)
- [ ] Build **Shatter Test Block** (`KineticBlock` + `KineticBlockEntity`)
  - [ ] Require minimum RPM and Stress Units (SU)
  - [ ] Count up 40 ticks (2 seconds) while kinetic requirements are met; reset if power drops
  - [ ] Implement `triggerShatter()`: scan area/sublevel and call `level.destroyBlock(pos, true)` on any block not in `#create_outer_worlds:warp_shielded`
  - [ ] Add shatter sound effects and particle feedback
- [ ] Test shatter mechanic in-game with mixed protected and unprotected blocks

## Phase 2: Outer Worlds Dimension & Forgiving Void
- [ ] Create `outer_worlds` dimension type JSON (`data/create_outer_worlds/dimension_type/outer_worlds.json`)
- [ ] Create `outer_worlds` dimension & floating-island noise settings JSON using Nether blocks (e.g., `minecraft:netherrack`) as placeholder terrain
- [ ] Create **Crystal Linker** tool item
  - [ ] Register NeoForge Data Attachment / Data Component (`GlobalPos`) to store linked crystal/drive coordinates
  - [ ] Right-click a Celestial Drive / Crystal to bind the player to that block's location
- [ ] Implement **Forgiving Void** mechanic
  - [ ] Detect when a player falls below void threshold (or takes `FELL_OUT_OF_WORLD` damage) in `create_outer_worlds:outer_worlds`
  - [ ] Cancel void damage and teleport the player safely back to their linked crystal position
  - [ ] Apply brief Slow Falling / warp particle effects on rescue

## Phase 3: Impure Celestial Crystal & Two-Way Warping
- [ ] Create **Celestial Drive** block (`KineticBlock` + `KineticBlockEntity`)
- [ ] Create **Impure Celestial Crystal** item with **2 durability/uses**
  - [ ] Jump 1 (Overworld → Outer Worlds): Require RPM + SU for 2+ seconds, warp sublevel/ship to Outer Worlds, reduce durability to `1/2`
  - [ ] Jump 2 (Outer Worlds → Overworld): Require RPM + SU for 2+ seconds, warp sublevel/ship back to Overworld, shatter crystal (`0/2`), and trigger the unshielded block shatter backlash
  - [ ] Block warping from any dimension other than Overworld ↔ Outer Worlds (fizzle effect + warning message)
- [ ] Hook up **Create: Aeronautics** sublevel teleportation API (or physics ship abstraction layer)

## Phase 4: Pure Celestial Crystal & Unlimited Warping
- [ ] Create **Pure Celestial Crystal** item (no shatter penalty, unlimited or rechargeable uses)
- [ ] Allow saving arbitrary target coordinates (`GlobalPos`) to the Pure Celestial Crystal
- [ ] Support Pure Celestial Crystal inside the **Celestial Drive** (2+ seconds of required RPM & SU warps the Aeronautics sublevel to the saved location)

## Phase 5: Fluids, Molds & Create Crafting Recipes
- [ ] Register **Unrefined Celestial Slurry** fluid (`FluidType`, source/flowing fluids, bucket)
- [ ] Register **Brass Crystal Mold** item
- [ ] Add Create **Compacting** recipe (Heated Basin): Brass + Quartz → **Brass Crystal Mold**
- [ ] Add Create **Superheated Mixing** recipe: Quartz + Lapis + Sand → **Unrefined Celestial Slurry**
- [ ] Add Create **Spout Filling** recipe: Brass Crystal Mold + Unrefined Celestial Slurry → **Impure Celestial Crystal**
- [ ] Add Outer Worlds custom ores/resources and refining recipe: Impure Celestial Crystal + Outer Worlds materials → **Pure Celestial Crystal**
- [ ] Replace placeholder Nether blocks in the Outer Worlds dimension with custom Outer Worlds terrain and biomes
