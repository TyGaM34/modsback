package com.example.backmod.mixin;

import com.example.backmod.BackLocationManager;
import com.mojang.brigadier.ParseResults;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CommandManager.class)
public class CommandManagerMixin {

    // Перехватывает вызовы команды /spawn или /spawn <ник> перед телепортацией
    @Inject(method = "execute", at = @At("HEAD"))
    private void onCommandExecute(ParseResults<ServerCommandSource> parseResults, String command, CallbackInfo ci) {
        String cmd = command.trim().toLowerCase();
        if (cmd.startsWith("spawn") || cmd.startsWith("/spawn")) {
            ServerCommandSource source = parseResults.getContext().getSource();
            String[] args = command.trim().split("\\s+");

            if (args.length > 1) {
                // Если указан аргумент (например, /spawn TyGaM34)
                String targetName = args[1];
                if (source.getServer() != null) {
                    ServerPlayerEntity targetPlayer = source.getServer().getPlayerManager().getPlayer(targetName);
                    if (targetPlayer != null) {
                        BackLocationManager.saveLocation(targetPlayer);
                    }
                }
            } else {
                // Если игрок написал просто /spawn для себя
                ServerPlayerEntity player = source.getPlayer();
                if (player != null) {
                    BackLocationManager.saveLocation(player);
                }
            }
        }
    }
}
