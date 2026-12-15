package com.enderdevelopment.aeromail;

import net.minecraft.core.GlobalPos;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

public class WaypointFeatherItem extends Item {
    public WaypointFeatherItem(Properties properties) {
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
            player.sendSystemMessage(Component.literal("Feather is not attuned! Use a bound Pigeon Post first."));
            return InteractionResult.FAIL;
        }
        ServerLevel dest = serverLevel.getServer().getLevel(target.dimension());
        if (dest == null) {
            player.sendSystemMessage(Component.literal("Destination dimension not loaded."));
            return InteractionResult.FAIL;
        }
        BlockPos pos = target.pos();
        Vec3 vec = new Vec3(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5);

        serverLevel.playSound(null, player.blockPosition(), SoundEvents.PLAYER_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.5F);

        if (player instanceof ServerPlayer serverPlayer) {
            TeleportTransition transition = new TeleportTransition(
                    dest, vec, Vec3.ZERO, serverPlayer.getYHeadRot(), serverPlayer.getXRot(),
                    TeleportTransition.PLAY_PORTAL_SOUND);
            serverPlayer.teleport(transition);
            ModEvents.grantWaypointAdvancement(serverPlayer);
            serverPlayer.sendSystemMessage(Component.literal("You ride the wind to your waypoint."));
        }

        dest.playSound(null, pos, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
        stack.shrink(1);
        return InteractionResult.SUCCESS;
    }
}
