package com.gilla;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

/**
 * Monstre de Gilla. Base : Zombie (poursuite + attaque des joueurs deja geree),
 * mais plus rapide, plus fort, et il ne brule pas au soleil.
 * Il reutilise le rendu du zombie en attendant un vrai modele.
 */
public class GillaMonster extends Zombie {
    public GillaMonster(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createGillaAttributes() {
        return Zombie.createAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.34)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.MAX_HEALTH, 60.0);
    }

    @Override
    protected boolean isSunSensitive() {
        return false;
    }
}
