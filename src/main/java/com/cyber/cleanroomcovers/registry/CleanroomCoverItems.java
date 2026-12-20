package com.cyber.cleanroomcovers.registry;

import com.cyber.cleanroomcovers.CleanroomCovers;
import com.cyber.cleanroomcovers.compat.PhoenixCompat;
import com.cyber.cleanroomcovers.cover.CleanroomCoverPlacementValidator;
import com.gregtechceu.gtceu.api.cover.CoverDefinition;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.common.item.CoverPlaceBehavior;
import com.gregtechceu.gtceu.common.item.TooltipBehavior;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

public class CleanroomCoverItems {
    private static final GTRegistrate REGISTRATE = CleanroomCovers.REGISTRATE;

    public static final ItemEntry<ComponentItem> CLEANROOM_COVER = coverItem("cleanroom_cover", "Cleanroom Cover", () -> CleanroomCoverDefinitions.CLEANROOM_COVER);

    public static final ItemEntry<ComponentItem> STERILE_CLEANROOM_COVER = coverItem("sterile_cleanroom_cover", "Sterile Cleanroom Cover", () -> CleanroomCoverDefinitions.STERILE_CLEANROOM_COVER);

    // Null unless Phoenix Gregic Additions is loaded
    public static final ItemEntry<ComponentItem> BLAZING_CLEANROOM_COVER = PhoenixCompat.isLoaded()
            ? coverItem("blazing_cleanroom_cover", "Blazing Cleanroom Cover", () -> CleanroomCoverDefinitions.BLAZING_CLEANROOM_COVER)
            : null;

    private static ItemEntry<ComponentItem> coverItem(String path, String name, Supplier<CoverDefinition> coverDefinition) {
        var tooltipKey = "item." + CleanroomCovers.MOD_ID + "." + path + ".tooltip.";

        return REGISTRATE.item(path, ComponentItem::create)
                .lang(name)
                // Attached together: Registrate doesn't keep the order of separate onRegister callbacks, and the validator must come first
                .onRegister(item -> item.attachComponents(new CleanroomCoverPlacementValidator(coverDefinition), new CoverPlaceBehavior(coverDefinition.get()), tooltip(tooltipKey)))
                .register();
    }

    private static TooltipBehavior tooltip(String tooltipKey) {
        return new TooltipBehavior(lines -> {
            lines.add(Component.translatable(tooltipKey + "0"));
            lines.add(Component.translatable(tooltipKey + "1"));
            lines.add(Component.translatable(tooltipKey + "2"));
        });
    }

    // no-op
    public static void init() { }
}
