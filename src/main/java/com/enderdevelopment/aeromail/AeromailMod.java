package com.enderdevelopment.aeromail;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AeromailMod implements ModInitializer {
    public static final String MOD_ID = "aeromail";
    public static final Logger LOGGER = LoggerFactory.getLogger("aeromail");

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
        LOGGER.info("Aeromail initialized: pigeons are ready to fly.");
    }
}
