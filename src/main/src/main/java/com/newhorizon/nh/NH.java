package com.newhorizon.nh;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(NH.MOD_ID)
public class NH {
    // Наш modid
    public static final String MOD_ID = "nh";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NH(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("New Horizon инициализируется. Путь к звездам открыт.");
        
        // Сюда мы позже добавим регистрацию блоков, предметов и энергии
    }

    // Утилита для создания ResourceLocation (например, nh:luna)
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
