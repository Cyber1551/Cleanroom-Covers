package com.cyber.cleanroomcovers.compat;

import com.cyber.cleanroomcovers.CleanroomCovers;
import com.gregtechceu.gtceu.api.machine.multiblock.CleanroomType;
import net.minecraftforge.fml.ModList;

// Optional Phoenix Gregic Additions integration. Looked up by name only: no compile-time dependency on that mod.
public class PhoenixCompat {
    public static final String MOD_ID = "phoenix_gregic_additons";
    public static final String BLAZING_TYPE = "blazing_cleanroom";

    private static Boolean _loaded;

    public static boolean isLoaded() {
        if (_loaded == null) {
            _loaded = ModList.get().isLoaded(MOD_ID);
        }

        return _loaded;
    }

    // Null when the mod is absent, or when it is loaded with its blazing cleanroom disabled
    public static CleanroomType blazingType() {
        return CleanroomType.getByName(BLAZING_TYPE);
    }

    public static void warnIfTypeMissing() {
        if (!isLoaded() || blazingType() != null) {
            return;
        }

        CleanroomCovers.LOGGER.warn("[{}] {} is loaded but cleanroom type '{}' is not registered; the Blazing Cleanroom Cover will not grant cleanroom access",
                CleanroomCovers.MOD_ID, MOD_ID, BLAZING_TYPE);
    }
}
