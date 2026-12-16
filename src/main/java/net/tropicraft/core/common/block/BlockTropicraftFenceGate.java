package net.tropicraft.core.common.block;

import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.SoundType;

public class BlockTropicraftFenceGate extends BlockFenceGate {

    public BlockTropicraftFenceGate(BlockPlanks.EnumType p_i46394_1_, SoundType soundType) {
        super(p_i46394_1_);
        this.setSoundType(soundType);
    }
}