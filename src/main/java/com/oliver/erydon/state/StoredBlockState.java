package com.oliver.erydon.state;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.level.block.state.BlockState;

/** Keep native Name/Properties output and accept lowercase state keys embedded in shared mod data. */
public final class StoredBlockState {
    private StoredBlockState() {}

    public static final Codec<BlockState> CODEC = Codec.withAlternative(BlockState.CODEC,
            CompoundTag.CODEC.comapFlatMap(tag -> BlockState.CODEC.parse(NbtOps.INSTANCE, current(tag)),
                    NbtUtils::writeBlockState));

    static CompoundTag current(CompoundTag tag) {
        if (tag.contains("Name") || !tag.contains("id")) return tag;
        var copy = tag.copy();
        copy.put("Name", copy.get("id"));
        copy.remove("id");
        if (copy.contains("properties")) {
            copy.put("Properties", copy.get("properties"));
            copy.remove("properties");
        }
        return copy;
    }
}
