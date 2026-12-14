package com.gilla;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.ZombieRenderer;

public class GillaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Rendu du zombie en attendant un modele custom
        EntityRendererRegistry.register(ModEntities.GILLA_MONSTER, ZombieRenderer::new);
    }
}
