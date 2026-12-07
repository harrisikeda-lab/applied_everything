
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

    // AE2's maximum supported basic-cell byte capacity:
    // (Integer.MAX_VALUE + 1) / 8
    public static final int MAX_CELL_BYTES =
            (int) (((long) Integer.MAX_VALUE + 1L) / 8L);

    public ae2(Properties properties) {
        super(properties.stacksTo(1));
    }

    // This cell stores items, not fluids.
    @Override
    public AEKeyType getKeyType() {
        return AEKeyType.items();
    }

    // Maximum storage capacity supported by AE2's basic-cell API.
    @Override
    public int getBytes(ItemStack cellItem) {
        return MAX_CELL_BYTES;
    }

    // Minimize the storage cost assigned to each distinct item type.
    @Override
    public int getBytesPerType(ItemStack cellItem) {
        return 1;
    }

    // Supports up to 63 different item types.
    @Override
    public int getTotalTypes(ItemStack cellItem) {
        return 63;
    }

    // No passive AE energy drain.
    @Override
    public double getIdleDrain() {
        return 0.0;
    }

    // Cell Workbench fuzzy mode.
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

    // Show AE2's normal storage information in the tooltip.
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
