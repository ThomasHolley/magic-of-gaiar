package com.gaiaryde.magicofgaiar.item;

import com.gaiaryde.magicofgaiar.MagicOfGaiar;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final ResourceKey<Item> FIREBOMB_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "firebomb_scepter")
    );

    public static final Item FIREBOMB_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            FIREBOMB_SCEPTER_KEY,
            new FireBombScepterItem(new Item.Properties().setId(FIREBOMB_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> FIRE_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "fire_scepter")
    );

    public static final Item FIRE_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            FIRE_SCEPTER_KEY,
            new FireScepterItem(new Item.Properties().setId(FIRE_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> ICE_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "ice_scepter")
    );

    public static final Item ICE_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            ICE_SCEPTER_KEY,
            new IceScepterItem(new Item.Properties().setId(ICE_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> TELEPORT_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "teleport_scepter")
    );

    public static final Item TELEPORT_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            TELEPORT_SCEPTER_KEY,
            new TeleportScepterItem(new Item.Properties().setId(TELEPORT_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> CHICKEN_KING_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "chicken_king_scepter")
    );

    public static final Item CHICKEN_KING_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            CHICKEN_KING_SCEPTER_KEY,
            new ChickenKingScepterItem(new Item.Properties().setId(CHICKEN_KING_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> POISON_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "poison_scepter")
    );

    public static final Item POISON_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            POISON_SCEPTER_KEY,
            new PoisonScepterItem(new Item.Properties().setId(POISON_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> TRANSFORM_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "transform_scepter")
    );

    public static final Item TRANSFORM_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            TRANSFORM_SCEPTER_KEY,
            new TransformScepterItem(new Item.Properties().setId(TRANSFORM_SCEPTER_KEY).stacksTo(1))
    );

    public static final ResourceKey<Item> LIGHTNING_SCEPTER_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(MagicOfGaiar.MOD_ID, "lightning_scepter")
    );

    public static final Item LIGHTNING_SCEPTER = Registry.register(
            BuiltInRegistries.ITEM,
            LIGHTNING_SCEPTER_KEY,
            new LightningScepterItem(new Item.Properties().setId(LIGHTNING_SCEPTER_KEY).stacksTo(1))
    );

    public static void registerItems() {
        MagicOfGaiar.LOGGER.info("Registering items for " + MagicOfGaiar.MOD_ID);

    }
}