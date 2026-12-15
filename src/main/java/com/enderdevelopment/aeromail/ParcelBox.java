package com.enderdevelopment.aeromail;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class ParcelBox {
    private ParcelBox() {
    }

    public static List<ItemStack> takeInventory(net.minecraft.world.entity.player.Player player, int maxStacks) {
        List<ItemStack> taken = new ArrayList<>();
        for (int i = 0; i < player.getInventory().getContainerSize() && taken.size() < maxStacks; i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (!stack.isEmpty() && stack.getItem() != ModItems.PIGEON_POST
                    && stack.getItem() != ModItems.FEATHER_PARCEL
                    && stack.getItem() != ModItems.WAYPOINT_FEATHER) {
                taken.add(stack.copy());
                player.getInventory().setItem(i, ItemStack.EMPTY);
            }
        }
        return taken;
    }
}
