package com.hearl95.appliedeverything.client;

import com.hearl95.appliedeverything.AppliedEverything;
import com.hearl95.appliedeverything.client.ponder.ModPonderPlugin;
import com.hearl95.appliedeverything.items.blocks.ItemGen.ModBlockEntities;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;

import dev.engine_room.flywheel.lib.visualization.SimpleBlockEntityVisualizer;

import net.createmod.ponder.foundation.PonderIndex;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = AppliedEverything.MODID, value = Dist.CLIENT)
public final class CreativeNuggetGeneratorClient {

    private CreativeNuggetGeneratorClient() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                ModBlockEntities.CREATIVE_NUGGET_GENERATOR.get(),
                CreativeNuggetGeneratorRenderer::new);
    }

    // Spinning shaft drawn by Flywheel, the same visual Create's encased shafts use.
    @SubscribeEvent
    public static void registerFlywheelVisual(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            SimpleBlockEntityVisualizer
                    .builder(ModBlockEntities.CREATIVE_NUGGET_GENERATOR.get())
                    .factory(SingleAxisRotatingVisual::shaft)
                    .skipVanillaRender(be -> true)
                    .apply();

            // Ponder scenes (hold W over the item in the inventory).
            PonderIndex.addPlugin(new ModPonderPlugin());
        });
    }
}
