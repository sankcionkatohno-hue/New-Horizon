package com.newhorizon.nh.block;

import com.newhorizon.nh.NH;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NH.MOD_ID);

    public static final DeferredBlock<Block> CREATIVE_NH_GENERATOR = BLOCKS.register("creative_nh_generator",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f)));
}
