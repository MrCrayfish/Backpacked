package com.mrcrayfish.backpacked.mixin.common;

import com.mrcrayfish.backpacked.event.BackpackedEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Bartering by throwing a gold ingot on the ground does not go through a player interaction,
 * so piglins picking up a thrown item would never be detected by the interact challenge.
 * Posts an event crediting the player who threw the item when an adult piglin picks it up.
 */
@Mixin(PiglinAi.class)
public class PiglinAiMixin
{
    @Inject(method = "pickUpItem", at = @At(value = "HEAD"))
    private static void backpacked$OnPickUpItemHead(ServerLevel level, Piglin piglin, ItemEntity itemEntity, CallbackInfo ci)
    {
        if(piglin.isBaby())
            return;
        if(itemEntity.getOwner() instanceof ServerPlayer player)
        {
            BackpackedEvents.PIGLIN_BARTER.post().handle(piglin, player, itemEntity.getItem());
        }
    }
}
