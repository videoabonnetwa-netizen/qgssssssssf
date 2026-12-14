package com.gilla;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class GillaMod implements ModInitializer {
    public static final String MOD_ID = "gilla";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModItems.init();
        ModBlocks.init();
        ModEntities.init();
        GillaGame.init();
    }
}
