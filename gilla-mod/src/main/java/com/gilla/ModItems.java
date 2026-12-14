package com.gilla;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {
    /** Boulon : monnaie obtenue au recycleur. */
    public static final Item BOLT = register("bolt", new Item.Properties());
    /** Carte d'acces : ouvre la porte verrouillee. */
    public static final Item KEYCARD = register("keycard", new Item.Properties().stacksTo(1));

    private static Item register(String name, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, GillaMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(props.setId(key)));
    }

    public static void init() {}
}
