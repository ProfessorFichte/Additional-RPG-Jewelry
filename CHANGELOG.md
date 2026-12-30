# Changelog

All notable changes to Additional Jewelry are documented in this file.
The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [2.4.1+1.21.1]

### Changed

- Completed the German translation

### Fixed

- Fixed the German, Spanish, French, Russian and Ukrainian translations not being loaded
- Fixed the smelting recipes of the Witcher Compat Jewelry being loaded without the Witcher mod
- The gems now also show up in the Additional Jewelry creative tab on Fabric
- Fabric: the Jeweler always sells the additional jewelry. Nothing of it showed up when this mod loaded before Jewelry

## [2.4.0+1.21.1]

### Added

- Gem cuts for the mrpg-lib Attributes using Jewelrys new Gem Socketing System

### Changed

- Adopt More RPG Library 2.8.0
- **MODPACK DEVS:** More RPG Library 2.8.0 renamed its mod id from `more_rpg_classes` to `mrpg_lib` (Java packages, registry ids, spells, tags, loot functions). This mod does not reference any `more_rpg_classes:`-namespaced ids in its own data files, but if your datapack/modpack references More RPG Library content directly by namespace, update those references too

## [2.3.1+1.21.1]

### Changed

- Drop Forgified Fabric API (FFAPI) as a required dependency

### Fixed

- Fixed the Witcher Compat Jewelry not having an item Model

## [2.3.0+1.21.1]

### Added

- Implemented Datagen for Models, Translations, Item Tags & Recipes

### Changed

- Adopt Spell Engine 1.10 - Thanks Daedelus for the PR!

## [2.2.2+1.21.1]

### Added

- Add conditional smelting recipes for witcher jewelry

### Fixed

- Fix wrong malachite necklace recipe
- Fix typo with unique forest jewelry (nature spell power)

## [2.2.1+1.21.1]

### Added

- Add conditional attributes for Witcher Steel Jewelry if the combat roll mod is loaded
- Add conditional attributes for Rage Jewelry if the critical strike mod is loaded
- Enable unique nature spell power jewelry for rulft's druid mod

### Fixed

- Fix attributes from jewelry not working in trinkets slot

## [2.2.0+1.21.1]

### Added

- Neoforge Beta!
- Added 2 new Gems -> Aquamarine & Malachite
- Added Malachite & Aquamarine Ring's and Necklaces
- Add Unique Nature Power Ring and Necklace (Will be enabled once the Druid Mod from Rulft44 is released!)

### Changed

- Move to Architectury Enviroment for Multiloader
- Aquamarine Jewelry will give Air- & Water-Spell Power
- Malachite Jewelry will give Earth- & Nature-Spell Power
- Normal Rings & Necklaces now get injected in Jeweler Trades
- Slightly Buff the Rage Ring & Necklace

### Removed

- Removed Earth, Ocean & Sky Base & Netherite Necklaces & Rings

## [2.1.1+1.21.1]

### Changed

- Update to newest Jewelry & Spell Power & MRPG Lib Version
- Nerf Rage Jewelry

## [2.1.0+1.21.1]

### Added

- Visual Enhancement Update!
- Add new Spell Vampire jewelry
- Added Steel, Dark Steel, Silver & Meteorite Silver Necklace Variants
- Added a Unique Witcher Ring & Necklace
- Add dismantle Recipes for lower tier jewelry

### Changed

- Update some lore description and item names of Unique Jewelry
- Buffed Vampire Lifesteal melee jewelry

### Removed

- Witcher Medallions got removed, they will be reintroduced in the Witcher Mod with new functions

## [2.0.5+1.21.1]

### Changed

- Changed Translation for Aether Related Jewelry
- Update Loot Tags

## [2.0.4+1.21.1]

### Changed

- **CONFIG** your config file will get re-set, new config file items_v6 got created

### Fixed

- Fixed Combatroll Mod Typo - Cat School Jewelry

## [2.0.3+1.21.1]

### Changed

- Redesigned some witcher medallion assets

### Fixed

- Fixed mipmap texture issue #5

## [2.0.2+1.21.1]

### Added

- Added combat roll attributes to the cat school medallion and the dark steel ring

### Changed

- **CONFIG** your config file will get re-set, new config file items_v5 got created
- Make witcher jewelry optional, only gets created if the witcher mod is loaded

## [2.0.1+1.21.1]

### Fixed

- Fixed a typo in the rpg series tags

## [2.0.0+1.21.1]

### Added

- 1.21.x Release!
