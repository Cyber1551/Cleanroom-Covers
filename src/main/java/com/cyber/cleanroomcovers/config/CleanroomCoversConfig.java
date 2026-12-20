package com.cyber.cleanroomcovers.config;

import net.minecraftforge.common.ForgeConfigSpec;

// Server config (cleanroomcovers-server.toml): per world/server, synced to clients
public class CleanroomCoversConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue MAX_COVERS_PER_MACHINE;

    static {
        var builder = new ForgeConfigSpec.Builder();

        MAX_COVERS_PER_MACHINE = builder
                .comment("How many cleanroom covers one machine can hold.",
                        "A machine never holds two covers of the same cleanroom type, and each cover uses one face.")
                .defineInRange("maxCoversPerMachine", 1, 1, 3);

        SPEC = builder.build();
    }

    // Falls back to the default while no world/server has loaded the config
    public static int maxCoversPerMachine() {
        if (!SPEC.isLoaded()) {
            return 1;
        }

        return MAX_COVERS_PER_MACHINE.get();
    }
}
