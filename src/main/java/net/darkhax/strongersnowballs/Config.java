// Adapted from Darkhax by JustHari01 for Fabric 1.21.1, 2026-12-30. LGPL-2.1-only.
package net.darkhax.strongersnowballs;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.Expose;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Config {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();

    @Expose
    public float snowballDamage = 3f;

    @Expose
    public SlownessEffect slownessEffect = new SlownessEffect();

    @Expose
    public boolean damageAllMobs = false;
    
    public static class SlownessEffect {

        @Expose
        public boolean enabled = true;

        @Expose
        public int durationTicks = 35;

        @Expose
        public int amplifier = 10;

        @Expose
        public float chance = 1f;
    }

    public static Config load(File configFile) {

        Config config = new Config();

        // Attempt to load existing config file
        if (configFile.exists()) {

            try (FileReader reader = new FileReader(configFile)) {

                config = GSON.fromJson(reader, Config.class);
                if (config == null || config.slownessEffect == null || !Float.isFinite(config.snowballDamage)
                        || config.snowballDamage < 0 || config.slownessEffect.durationTicks < 0
                        || config.slownessEffect.amplifier < 0 || config.slownessEffect.amplifier > 255
                        || !Float.isFinite(config.slownessEffect.chance) || config.slownessEffect.chance < 0
                        || config.slownessEffect.chance > 1) {
                    throw new IllegalArgumentException("Invalid snowball or slowness settings");
                }
                return config;
            }

            catch (Exception e) {

                Constants.LOG.error("Could not read config file {}. Defaults will be used.", configFile.getAbsolutePath());
                Constants.LOG.catching(e);
                return new Config();
            }
        }

        else {

            Constants.LOG.info("Creating a new config file at {}.", configFile.getAbsolutePath());
            configFile.getParentFile().mkdirs();
        }

        try (FileWriter writer = new FileWriter(configFile)) {

            GSON.toJson(config, writer);
            Constants.LOG.info("Saved config file.");
        }

        catch (Exception e) {

            Constants.LOG.error("Could not write config file '{}'!", configFile.getAbsolutePath());
            Constants.LOG.catching(e);
        }

        return config;
    }
}
