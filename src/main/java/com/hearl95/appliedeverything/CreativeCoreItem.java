
package com.hearl95.appliedeverything;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import net.neoforged.neoforge.common.NeoForgeMod;

import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class CreativeCoreItem extends Item implements ICurioItem {

    // Unique ID for this item's flight modifier
    private static final ResourceLocation FLIGHT_MODIFIER_ID =
            ResourceLocation.fromNamespaceAndPath(
                    "applied_everything",
                    "creative_core_flight"
            );

    public CreativeCoreItem(Properties properties) {
        super(properties);
    }

    // Grant flight while equipped in a Curios slot
    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {

        if (slotContext.entity() instanceof ServerPlayer player
                && !player.isCreative()
                && !player.isSpectator()) {

            AttributeInstance flightAttribute =
                    player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT);

            if (flightAttribute != null
                    && !flightAttribute.hasModifier(FLIGHT_MODIFIER_ID)) {

                flightAttribute.addTransientModifier(
                        new AttributeModifier(
                                FLIGHT_MODIFIER_ID,
                                1.0,
                                AttributeModifier.Operation.ADD_VALUE
                        )
                );
            }
        }
    }

    // Remove flight when unequipped
    @Override
    public void onUnequip(
            SlotContext slotContext,
            ItemStack newStack,
            ItemStack stack
    ) {

        if (slotContext.entity() instanceof ServerPlayer player
                && !player.isCreative()
                && !player.isSpectator()) {

            // Keep flight if another Creative Core replaces this one
            if (newStack.isEmpty()
                    || newStack.getItem() != stack.getItem()) {

                AttributeInstance flightAttribute =
                        player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT);

                if (flightAttribute != null) {
                    flightAttribute.removeModifier(FLIGHT_MODIFIER_ID);
                }
            }
        }
    }

    // Existing Creative Core tooltip
    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            List<Component> tooltip,
            TooltipFlag flag
    ) {

        tooltip.add(
                Component.translatable(
                        "tooltip.applied_everything.creative_core"
                ).withStyle(ChatFormatting.AQUA)
        );

        super.appendHoverText(stack, context, tooltip, flag);
    }
}