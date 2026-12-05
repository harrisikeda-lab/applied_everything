
package com.hearl95.appliedeverything;

import com.hearl95.appliedeverything.items.ModItems;
import com.hearl95.appliedeverything.items.blocks.ModBlocks;
import com.hearl95.appliedeverything.items.blocks.ItemGen.CreativeNuggetGeneratorBlockEntity;
import com.hearl95.appliedeverything.items.blocks.ItemGen.ModBlockEntities;
import com.hearl95.appliedeverything.sounds.ModSounds;

import com.simibubi.create.api.stress.BlockStressValues;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(AppliedEverything.MODID)
public class AppliedEverything {

    public static final String MODID = "applied_everything";

    public AppliedEverything(
            IEventBus modEventBus,
            ModContainer modContainer
    ) {

        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlockEntities.register(modEventBus);

        ModCreativeModeTabs.register(modEventBus);
        ModSounds.register(modEventBus);

        // Register the generator's fluid and item capabilities.
        modEventBus.addListener(
                CreativeNuggetGeneratorBlockEntity::registerCapabilities
        );

        // Register Create stress impact.
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

        event.enqueueWork(() -> {

            BlockStressValues.IMPACTS.register(
                    ModBlocks.creative_nugget_generator.get(),
                    () -> 4.0
            );

        });
    }
}