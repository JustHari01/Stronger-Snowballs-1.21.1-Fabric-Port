// Adapted from Darkhax by JustHari01 for Fabric 1.21.1, 2026-12-30. LGPL-2.1-only.
package net.darkhax.strongersnowballs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class StrongerSnowballsFabric implements ModInitializer {

    @Override
    public void onInitialize() {

        new StrongerSnowballsCommon(FabricLoader.getInstance().getConfigDir().resolve(Constants.MOD_ID + ".json").toFile());
    }
}