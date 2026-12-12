package com.mrcrayfish.backpacked.event.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface PiglinBarter
{
    void handle(Piglin piglin, ServerPlayer player, ItemStack stack);
}
