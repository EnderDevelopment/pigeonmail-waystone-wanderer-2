package com.enderdevelopment.aeromail;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("aeromail")
                    .executes(context -> {
                        context.getSource().sendSuccess(
                                () -> Component.literal("Aeromail: bind a Pigeon Post to a block, address a Feather Parcel with it, and send goods home. Attune a Waypoint Feather to travel yourself."),
                                false);
                        return 1;
                    }));
        });
    }
}
