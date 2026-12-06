package com.hearl95.appliedeverything.client.ponder;

import com.hearl95.appliedeverything.AppliedEverything;
import com.hearl95.appliedeverything.items.blocks.ModBlocks;

import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;

import net.minecraft.resources.ResourceLocation;

public class ModPonderPlugin implements PonderPlugin {

    @Override
    public String getModId() {
        return AppliedEverything.MODID;
    }

    @Override
    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        // "creative_nugget_generator" = the schematic file name under assets/applied_everything/ponder/
        helper.forComponents(ModBlocks.creative_nugget_generator.getId())
                .addStoryBoard("creative_nugget_generator", ModPonderScenes::creativeNuggetGenerator);
    }
}
