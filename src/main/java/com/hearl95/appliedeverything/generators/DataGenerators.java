package com.hearl95.appliedeverything.generators;

import com.hearl95.appliedeverything.items.ModItems;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import top.theillusivec4.curios.api.CuriosDataProvider;

@EventBusSubscriber(modid = "applied_everything")
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();
        ExistingFileHelper efh = event.getExistingFileHelper();

        gen.addProvider(event.includeServer(), new ItemTags(output, lookup, efh));
        gen.addProvider(event.includeServer(), new CurioSlots(output, efh, lookup));
    }

    // Puts the Creative Core in the curios:charm tag
    static class ItemTags extends ItemTagsProvider {

        private static final TagKey<Item> CHARM = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath("curios", "charm"));

        ItemTags(PackOutput output,
                 CompletableFuture<HolderLookup.Provider> lookup,
                 ExistingFileHelper efh) {
            super(output, lookup,
                    CompletableFuture.completedFuture(TagsProvider.TagLookup.empty()),
                    "applied_everything", efh);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(CHARM).add(ModItems.creative_core.get());
        }
    }

    // Gives players a charm slot
    static class CurioSlots extends CuriosDataProvider {

        CurioSlots(PackOutput output,
                   ExistingFileHelper efh,
                   CompletableFuture<HolderLookup.Provider> registries) {
            super("applied_everything", output, efh, registries);
        }

        @Override
        public void generate(HolderLookup.Provider registries, ExistingFileHelper efh) {
            createEntities("players").addPlayer().addSlots("charm");
        }
    }
}