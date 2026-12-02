package com.hearl95.appliedeverything;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

public class ExcaliburItem extends SwordItem {
    public ExcaliburItem(Tier tier, Item.Properties properties) {
        super(tier, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        
        // Define the red name
        Component name = Component.literal("Maddox").withStyle(ChatFormatting.RED);
        
        // Inject the name into the translation string and make the whole thing gold
        tooltip.add(Component.translatable("tooltip.applied_everything.excalibur", name)
                .withStyle(ChatFormatting.GOLD));
        
        super.appendHoverText(stack, context, tooltip, flag);
    }
}