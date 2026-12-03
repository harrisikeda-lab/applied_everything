package com.hearl95.appliedeverything;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(AppliedEverything.MODID)
public class AppliedEverything {

    public static final String MODID = "applied_everything";

    public AppliedEverything(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModSounds.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

    }

    private void commonSetup(FMLCommonSetupEvent event) {
  
    }

}
