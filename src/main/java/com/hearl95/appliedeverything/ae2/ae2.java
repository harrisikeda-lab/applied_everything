
package com.hearl95.appliedeverything.ae2;

import java.util.List;

import appeng.api.config.FuzzyMode;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.cells.IBasicCellItem;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

public class ae2 extends Item implements IBasicCellItem {

    public static final int MAX_CELL_BYTES =
            (int) (((long) Integer.MAX_VALUE + 1L) / 8L);

    public ae2(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public AEKeyType getKeyType() {
        return AEKeyType.items();
    }

    @Override
    public int getBytes(ItemStack cellItem) {
        return MAX_CELL_BYTES;
    }

    @Override
    public int getBytesPerType(ItemStack cellItem) {
        return 1;
    }

    @Override
    public int getTotalTypes(ItemStack cellItem) {
        return 63000;
    }

    @Override
    public double getIdleDrain() {
        return 0.0;
    }

    @Override
    public FuzzyMode getFuzzyMode(ItemStack stack) {
        return stack.getOrDefault(
                AEComponents.STORAGE_CELL_FUZZY_MODE,
                FuzzyMode.IGNORE_ALL
        );
    }

    @Override
    public void setFuzzyMode(
            ItemStack stack,
            FuzzyMode mode
    ) {
        stack.set(
                AEComponents.STORAGE_CELL_FUZZY_MODE,
                mode
        );
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            List<Component> tooltip,
            TooltipFlag flag
    ) {
        IBasicCellItem.super.addCellInformationToTooltip(
                stack,
                tooltip
        );

        super.appendHoverText(stack, context, tooltip, flag);
    }
}
