package com.cyber.cleanroomcovers;

import com.cyber.cleanroomcovers.compat.PhoenixCompat;
import com.cyber.cleanroomcovers.config.CleanroomCoversConfig;
import com.cyber.cleanroomcovers.registry.CleanroomCoverItems;
import com.cyber.cleanroomcovers.registry.CleanroomCoversCreativeTab;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CleanroomCovers.MOD_ID)
public class CleanroomCovers {
    public static final String MOD_ID = "cleanroomcovers";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final GTRegistrate REGISTRATE = GTRegistrate.create(MOD_ID);

    public CleanroomCovers() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        REGISTRATE.registerRegistrate();
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, CleanroomCoversConfig.SPEC);
        modBus.addListener(this::commonSetup);
        CleanroomCoverItems.init();
        CleanroomCoversCreativeTab.init(modBus);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // All GT registration (including other mods' cleanroom types) is finished by now
        event.enqueueWork(PhoenixCompat::warnIfTypeMissing);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
