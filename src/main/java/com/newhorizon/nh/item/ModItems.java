package com.newhorizon.nh.item;

import com.newhorizon.nh.NH;
import com.newhorizon.nh.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NH.MOD_ID);

    public static final DeferredItem<BlockItem> CREATIVE_NH_GENERATOR = ITEMS.registerSimpleBlockItem(ModBlocks.CREATIVE_NH_GENERATOR);
}
