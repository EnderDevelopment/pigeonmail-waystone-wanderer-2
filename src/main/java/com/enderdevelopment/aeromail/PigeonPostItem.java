package com.enderdevelopment.aeromail;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.List;

public class PigeonPostItem extends Item {
    public static final Codec<GlobalPos> TARGET_CODEC = GlobalPos.CODEC.fieldOf("aeromail_target").codec();

    public PigeonPostItem(Properties properties) {
        super(properties);
    }

    public static GlobalPos getTarget(ItemStack stack) {
        return stack.get(DataComponents.CUSTOM_DATA) == null ? null : readTarget(stack);
    }

    private static GlobalPos readTarget(ItemStack stack) {
        try {
            return stack.get(DataComponents.CUSTOM_DATA).copyTag().read("aeromail_target", GlobalPos.CODEC).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public static void setTarget(ItemStack stack, GlobalPos pos, String label) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag ->
                tag.store("aeromail_target", GlobalPos.CODEC, pos));
        stack.set(DataComponents.CUSTOM_NAME, Component.literal(label));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        ServerLevel serverLevel = (ServerLevel) level;
        BlockPos pos = context.getClickedPos();
        ItemStack stack = context.getItemInHand();

        setTarget(stack, GlobalPos.of(serverLevel.dimension(), pos),
                "Pigeon Post (" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ")");

        level.playSound(null, pos, SoundEvents.ALLAY_ITEM_GIVEN, SoundSource.PLAYERS, 1.0F, 1.0F);

        if (context.getPlayer() instanceof ServerPlayer player) {
            player.sendSystemMessage(
                    Component.literal("Post bound to " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ()));
        }
        return InteractionResult.SUCCESS;
    }
}
