package com.enderdevelopment.aeromail;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        // Advancements are granted directly from the item interactions,
        // so no event listeners are required here.
    }

    public static void grantParcelAdvancement(ServerPlayer player) {
        grant(player, "aeromail:parcel_sent");
    }

    public static void grantWaypointAdvancement(ServerPlayer player) {
        grant(player, "aeromail:waypoint_travelled");
    }

    private static void grant(ServerPlayer player, String id) {
        AdvancementHolder holder = ((net.minecraft.server.MinecraftServer) player.level().getServer()).getAdvancements().get(Identifier.parse(id));
        if (holder != null) {
            AdvancementProgress progress = player.getAdvancements().getOrStartProgress(holder);
            if (!progress.isDone()) {
                for (String criterion : progress.getRemainingCriteria()) {
                    player.getAdvancements().award(holder, criterion);
                }
            }
        }
    }
}
