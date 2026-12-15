package com.enderdevelopment.aeromail;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public final class ModItems {

    // 1. Define the Identifiers
    public static final Identifier PIGEON_POST_ID = Identifier.fromNamespaceAndPath(AeromailMod.MOD_ID, "pigeon_post");
    public static final Identifier FEATHER_PARCEL_ID = Identifier.fromNamespaceAndPath(AeromailMod.MOD_ID, "feather_parcel");
    public static final Identifier WAYPOINT_FEATHER_ID = Identifier.fromNamespaceAndPath(AeromailMod.MOD_ID, "waypoint_feather");

    // 2. RegistryKeys for the item ids
    public static final ResourceKey<Item> PIGEON_POST_KEY = ResourceKey.create(Registries.ITEM, PIGEON_POST_ID);
    public static final ResourceKey<Item> FEATHER_PARCEL_KEY = ResourceKey.create(Registries.ITEM, FEATHER_PARCEL_ID);
    public static final ResourceKey<Item> WAYPOINT_FEATHER_KEY = ResourceKey.create(Registries.ITEM, WAYPOINT_FEATHER_ID);

    // 3. Register the objects (the RegistryKey goes into the Properties via setId)
    public static final Item PIGEON_POST = register(
        PIGEON_POST_KEY,
        new PigeonPostItem(new Item.Properties()
            .setId(PIGEON_POST_KEY)
            .stacksTo(1))
    );

    public static final Item FEATHER_PARCEL = register(
        FEATHER_PARCEL_KEY,
        new FeatherParcelItem(new Item.Properties()
            .setId(FEATHER_PARCEL_KEY)
            .stacksTo(16))
    );

    public static final Item WAYPOINT_FEATHER = register(
        WAYPOINT_FEATHER_KEY,
        new WaypointFeatherItem(new Item.Properties()
            .setId(WAYPOINT_FEATHER_KEY)
            .stacksTo(16)
            .rarity(Rarity.RARE))
    );

    // Helper method for clean registration
    private static <T extends Item> T register(ResourceKey<Item> key, T item) {
        return net.minecraft.core.Registry.register(net.minecraft.core.registries.BuiltInRegistries.ITEM, key, item);
    }

    // Call this from the ModInitializer's onInitialize() to force class loading
    public static void init() {
    }

    private ModItems() {
    }
}
