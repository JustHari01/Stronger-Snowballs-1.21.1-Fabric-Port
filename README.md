# Stronger Snowballs (UNOFFICIAL)

Fabric 1.21.1 port of [Stronger Snowballs by Darkhax](https://github.com/Darkhax-Minecraft/Stronger-Snowballs/tree/dcd4eb39b92471746ec75d5fec39a502641e9292). Original work by Darkhax, adapted by JustHari01 on 2026-12-30 under [LGPL 2.1](LICENSE). Provided without warranty.

Install Fabric Loader 0.16.14+, Java 21 and Fabric API. Build with Gradle 8.14.3 and JDK 21 using gradle build. The output is in build/libs.

## Configuration

Start the server or game once, then edit config/strongersnowballs.json and restart. By default, striders and magma cubes take 3 base damage before armor. Vanilla blaze damage still applies. Slowness lasts 35 ticks at amplifier 10 with chance 1. Set damageAllMobs to true to enable damage on other living targets. Set slownessEffect.enabled to false to disable slowness.

## Changes

Ported the hit hook and entity tags to 1.21.1. Effects run on the logical server. Invalid or unreadable settings fall back to defaults without overwriting the original file.

To exempt cows from Slowness independently of damage, put the following JSON in data/strongersnowballs/tags/entity_type/immune_to_snowball_slowness.json in a 1.21.1 datapack. Use the separate hurt_by_snow tag for damage targets.

    {"replace":false,"values":["minecraft:cow"]}

AI tools assisted with porting, testing, icon preparation and documentation.
