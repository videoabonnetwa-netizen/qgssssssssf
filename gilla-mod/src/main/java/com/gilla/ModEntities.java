package com.gilla;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    private static final ResourceKey<EntityType<?>> MONSTER_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, GillaMod.id("gilla_monster"));

    public static final EntityType<GillaMonster> GILLA_MONSTER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, MONSTER_KEY,
            EntityType.Builder.of(GillaMonster::new, MobCategory.MONSTER)
                    .sized(0.7F, 2.0F)
                    .build(MONSTER_KEY));

    public static void init() {
        FabricDefaultAttributeRegistry.register(GILLA_MONSTER, GillaMonster.createGillaAttributes());
    }
}
