package com.cyber.cleanroomcovers.cover;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.cover.CoverDefinition;
import com.gregtechceu.gtceu.api.item.component.IInteractionItem;

import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;

import java.util.function.Supplier;

// Shows why a cleanroom cover can't be placed; the cover definition is resolved lazily, on use
public record CleanroomCoverPlacementValidator(Supplier<CoverDefinition> coverDefinition) implements IInteractionItem {
    @Override
    public InteractionResult onItemUseFirst(ItemStack itemStack, UseOnContext context) {
        var coverable = GTCapabilityHelper.getCoverable(context.getLevel(), context.getClickedPos(), context.getClickedFace());
        if (coverable == null) return InteractionResult.PASS;

        var reason = CleanroomCover.getRejectReason(coverable, coverDefinition.get());
        if (reason == null) return InteractionResult.PASS; // placeable

        // Message server-side only (sends to that client's action bar)
        if (context.getPlayer() instanceof ServerPlayer serverPlayer) {
            serverPlayer.displayClientMessage(reason.copy().withStyle(ChatFormatting.RED), true);
        }

        return InteractionResult.FAIL;
    }
}
