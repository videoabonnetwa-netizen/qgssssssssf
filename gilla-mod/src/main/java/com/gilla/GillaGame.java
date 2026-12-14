package com.gilla;

import com.mojang.brigadier.Command;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Mode "Be the Monster".
 *  /gilla monster : un joueur au hasard devient le monstre pendant 2 minutes
 *  /gilla stop    : arrete la partie
 * Toutes les 45 s, un "sonar" fait briller tout le monde quelques secondes.
 */
public class GillaGame {
    private static final int DURATION_TICKS = 20 * 120;
    private static final int PING_INTERVAL_TICKS = 20 * 45;
    private static final int PING_GLOW_TICKS = 20 * 3;

    private static ServerPlayer monster = null;
    private static int ticksLeft = 0;

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("gilla")
                        .then(Commands.literal("monster").executes(ctx -> start(ctx.getSource())))
                        .then(Commands.literal("stop").executes(ctx -> {
                            stop(ctx.getSource().getServer(), "Partie arretee.");
                            return Command.SINGLE_SUCCESS;
                        }))));

        ServerTickEvents.END_SERVER_TICK.register(GillaGame::tick);
    }

    private static int start(CommandSourceStack source) {
        MinecraftServer server = source.getServer();
        List<ServerPlayer> players = new ArrayList<>(server.getPlayerList().getPlayers());
        if (players.size() < 2) {
            source.sendFailure(Component.literal("Il faut au moins 2 joueurs."));
            return 0;
        }
        if (monster != null) {
            source.sendFailure(Component.literal("Une partie est deja en cours (/gilla stop)."));
            return 0;
        }
        monster = players.get(server.overworld().getRandom().nextInt(players.size()));
        ticksLeft = DURATION_TICKS;

        monster.addEffect(new MobEffectInstance(MobEffects.SPEED, DURATION_TICKS, 1, false, false));
        monster.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, DURATION_TICKS, 0, false, false));

        server.getPlayerList().broadcastSystemMessage(
                Component.literal(monster.getName().getString() + " est le MONSTRE ! Survivez 2 minutes."), false);
        return Command.SINGLE_SUCCESS;
    }

    private static void stop(MinecraftServer server, String reason) {
        if (monster != null) {
            monster.removeEffect(MobEffects.SPEED);
            monster.removeEffect(MobEffects.NIGHT_VISION);
            monster = null;
        }
        ticksLeft = 0;
        server.getPlayerList().broadcastSystemMessage(Component.literal(reason), false);
    }

    private static void tick(MinecraftServer server) {
        if (monster == null) {
            return;
        }
        if (!server.getPlayerList().getPlayers().contains(monster)) {
            stop(server, "Le monstre a quitte la partie.");
            return;
        }
        ticksLeft--;
        int elapsed = DURATION_TICKS - ticksLeft;
        if (elapsed > 0 && elapsed % PING_INTERVAL_TICKS == 0) {
            for (ServerPlayer p : server.getPlayerList().getPlayers()) {
                p.addEffect(new MobEffectInstance(MobEffects.GLOWING, PING_GLOW_TICKS, 0, false, false));
            }
            server.getPlayerList().broadcastSystemMessage(Component.literal("Sonar !"), false);
        }
        if (ticksLeft <= 0) {
            stop(server, "Temps ecoule : les survivants gagnent !");
        }
    }
}
