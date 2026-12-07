package com.junkfilter;

import static net.minecraft.server.command.CommandManager.literal;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class JunkFilter implements ModInitializer {
    public static final String MOD_ID = "junkfilter";
    public static final TagKey<Item> JUNK =
            TagKey.of(RegistryKeys.ITEM, new Identifier(MOD_ID, "junk"));

    // players who turned their filter OFF (resets on server restart)
    private static final Set<UUID> DISABLED = ConcurrentHashMap.newKeySet();

    public static boolean shouldBlock(PlayerEntity player, ItemStack stack) {
        return !DISABLED.contains(player.getUuid()) && stack.isIn(JUNK);
    }

    @Override
    public void onInitialize() {
        // /junkfilter  -> toggles the filter for yourself
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("junkfilter").executes(ctx -> {
                ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                boolean nowOff = DISABLED.add(player.getUuid());
                if (!nowOff) DISABLED.remove(player.getUuid());
                ctx.getSource().sendFeedback(
                    () -> Text.literal("Junk filter: " + (nowOff ? "OFF" : "ON")), false);
                return 1;
            })));
    }
}
