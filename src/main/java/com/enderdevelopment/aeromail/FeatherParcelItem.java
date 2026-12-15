package com.enderdevelopment.aeromail;

import net.minecraft.core.GlobalPos;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class FeatherParcelItem extends Item {
    public FeatherParcelItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        ServerLevel serverLevel = (ServerLevel) level;
        GlobalPos target = PigeonPostItem.getTarget(stack);
        if (target == null) {
            player.sendSystemMessage(Component.literal("Parcel is not addressed! Use a bound Pigeon Post first."));
            return InteractionResult.FAIL;
        }
        ServerLevel dest = serverLevel.getServer().getLevel(target.dimension());
        if (dest == null) {
            player.sendSystemMessage(Component.literal("Destination dimension not loaded."));
            return InteractionResult.FAIL;
        }
        BlockPos pos = target.pos();
        Vec3 vec = new Vec3(pos.getX() + 0.5, pos.getY() + 1.2, pos.getZ() + 0.5);

        List<ItemStack> delivered = ParcelBox.takeInventory(player, 9);

        ItemStack postStack = new ItemStack(ModItems.PIGEON_POST);
        ItemEntity post = new ItemEntity(dest, vec.x, vec.y, vec.z, postStack);
        post.setPickUpDelay(10);
        dest.addFreshEntity(post);

        for (ItemStack deliveredStack : delivered) {
            ItemEntity drop = new ItemEntity(dest, vec.x, vec.y, vec.z, deliveredStack);
            drop.setPickUpDelay(20);
            dest.addFreshEntity(drop);
        }

        dest.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 1.0F, 1.2F);
        stack.shrink(1);
        player.sendSystemMessage(Component.literal("Parcel sent! " + delivered.size() + " stack(s) delivered."));
        if (player instanceof ServerPlayer serverPlayer) {
            ModEvents.grantParcelAdvancement(serverPlayer);
        }
        return InteractionResult.SUCCESS;
    }
}
