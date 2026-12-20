package com.cyber.cleanroomcovers.cover;

import com.cyber.cleanroomcovers.config.CleanroomCoversConfig;
import com.gregtechceu.gtceu.api.capability.ICleanroomReceiver;
import com.gregtechceu.gtceu.api.capability.ICoverable;
import com.gregtechceu.gtceu.api.cover.CoverBehavior;
import com.gregtechceu.gtceu.api.cover.CoverDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblock.CleanroomType;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

public class CleanroomCover extends CoverBehavior {
    private final Supplier<CleanroomType> _cleanroomType;

    public CleanroomCover(CoverDefinition definition, ICoverable coverHolder, Direction attachedSide, Supplier<CleanroomType> cleanroomType) {
        super(definition, coverHolder, attachedSide);
        _cleanroomType = cleanroomType;
    }

    @Override
    public boolean canAttach() {
        return super.canAttach() && getRejectReason(coverHolder, coverDefinition) == null;
    }

    // Why a cleanroom cover of the given definition can't be attached to the given holder; null when it can
    public static Component getRejectReason(ICoverable coverHolder, CoverDefinition definition) {
        var machine = MetaMachine.getMachine(coverHolder.getLevel(), coverHolder.getPos());
        var cleanroomCovers = coverHolder.getCovers().stream().filter(c -> c instanceof CleanroomCover).toList();
        var maxCovers = CleanroomCoversConfig.maxCoversPerMachine();

        // One per machine (the default) keeps the original message for any second cover
        if (maxCovers == 1 && !cleanroomCovers.isEmpty()) {
            return Component.translatable("cover.cleanroomcovers.reject.already");
        }

        // Compared by definition: an optional cover's cleanroom type may be null
        if (cleanroomCovers.stream().anyMatch(c -> c.coverDefinition == definition)) {
            return Component.translatable("cover.cleanroomcovers.reject.same_type");
        }

        if (cleanroomCovers.size() >= maxCovers) {
            return Component.translatable("cover.cleanroomcovers.reject.max", maxCovers);
        }

        if (machine instanceof IMultiController || machine instanceof IMultiPart) {
            return Component.translatable("cover.cleanroomcovers.reject.multiblock");
        }

        if (!(machine instanceof ICleanroomReceiver)) {
            return Component.translatable("cover.cleanroomcovers.reject.not_receiver");
        }

        return null;
    }

    // May be null for an optional type whose mod didn't register it
    public CleanroomType getCleanroomType() {
        return _cleanroomType.get();
    }
}
