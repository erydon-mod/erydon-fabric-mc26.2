package com.oliver.erydon.block;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

/** A non-player use with a real target, stack and level. */
public final class TestUseContext extends UseOnContext {
    private TestUseContext(Level level, ItemStack stack, BlockHitResult hit) {
        super(level, null, InteractionHand.MAIN_HAND, stack, hit);
    }

    public static UseOnContext nonPlayer(Level level, ItemStack stack, BlockHitResult hit) {
        return new TestUseContext(level, stack, hit);
    }
}
