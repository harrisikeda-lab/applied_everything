
package com.hearl95.appliedeverything.sounds;

import com.hearl95.appliedeverything.AppliedEverything;
import java.util.function.Supplier;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(
                    BuiltInRegistries.SOUND_EVENT,
                    AppliedEverything.MODID
            );

    public static final Supplier<SoundEvent> APPLIED_EVERYTHING_TRACK =
            registerSoundEvent("applied_everything_track");

    public static final ResourceKey<JukeboxSong> APPLIED_EVERYTHING_TRACK_KEY =
            ResourceKey.create(
                    Registries.JUKEBOX_SONG,
                    ResourceLocation.fromNamespaceAndPath(
                            AppliedEverything.MODID,
                            "applied_everything_track"
                    )
            );

    private static Supplier<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id =
                ResourceLocation.fromNamespaceAndPath(
                        AppliedEverything.MODID,
                        name
                );

        return SOUND_EVENTS.register(
                name,
                () -> SoundEvent.createVariableRangeEvent(id)
        );
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
    
    private ModSounds() {
    }
}