// Adapted from Darkhax by JustHari01 for Fabric 1.21.1, 2026-12-30. LGPL-2.1-only.
package net.darkhax.strongersnowballs;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.entity.EntityType;

import java.io.File;

public class StrongerSnowballsCommon {

    public static StrongerSnowballsCommon instance;

    public final Config config;
    public final TagKey<EntityType<?>> HURT_BY_SNOW, IMMUNE;

    public StrongerSnowballsCommon(File configFile) {

        config = Config.load(configFile);
        HURT_BY_SNOW = TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Constants.MOD_ID, "hurt_by_snow"));

        IMMUNE = TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Constants.MOD_ID, "immune_to_snowball_slowness"));
        instance = this;
    }

    public static boolean tryPercentage(double percent) {

        return Math.random() < percent;
    }
}