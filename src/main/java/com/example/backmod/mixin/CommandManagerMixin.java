package com.example.backmod.mixin;

import com.example.backmod.BackLocationManager;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CommandManager.class)
public abstract class CommandManagerMixin {

    @Inject(method = "executeWithPrefix", at = @At("HEAD"))
    private void onCommandExecute(ServerCommandSource source, String command, CallbackInfo ci) {
        String cleanCmd = command.trim();
        if (cleanCmd.startsWith("/")) {
            cleanCmd = cleanCmd.substring(1);
        }

        String lower = cleanCmd.toLowerCase();
        if (lower.startsWith("spawn")) {
            String[] args = cleanCmd.split("\\s+");

            if (args.length > 1) {
                // Если команда была вида /spawn TyGaM34
                String targetName = args[1];
                if (source.getServer() != null) {
                    ServerPlayerEntity targetPlayer = source.getServer().getPlayerManager().getPlayer(targetName);
                    if (targetPlayer != null) {
                        BackLocationManager.saveLocation(targetPlayer);
                    }
                }
            } else {
                // Если игрок написал просто /spawn
                ServerPlayerEntity player = source.getPlayer();
                if (player != null) {
                    BackLocationManager.saveLocation(player);
                }
            }
        }
    }
}
