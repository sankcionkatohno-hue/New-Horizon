package com.newhorizon.nh;

import com.newhorizon.nh.block.ModBlocks;
import com.newhorizon.nh.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(NH.MOD_ID)
public class NH {
    public static final String MOD_ID = "nh";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NH(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("New Horizon инициализируется. Путь к звездам открыт.");
        
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
