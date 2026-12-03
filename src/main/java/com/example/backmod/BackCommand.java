package com.example.backmod;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.TeleportTarget;

public class BackCommand {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("back")
            .executes(context -> {
                ServerCommandSource source = context.getSource();
                ServerPlayerEntity player = source.getPlayer();

                if (player == null) {
                    source.sendError(Text.literal("Только игрок может использовать /back"));
                    return 0;
                }

                PlayerLocation loc = BackLocationManager.getLocation(player.getUuid());

                if (loc == null) {
                    player.sendMessage(Text.literal("Нет точки для возврата (вы не умирали и вас не тепали на спавн)!").formatted(Formatting.RED), false);
                    return 0;
                }

                ServerWorld targetWorld = source.getServer().getWorld(loc.dimension());
                if (targetWorld == null) {
                    player.sendMessage(Text.literal("Мир недоступен!").formatted(Formatting.RED), false);
                    return 0;
                }

                TeleportTarget target = new TeleportTarget(
                        targetWorld,
                        loc.pos(),
                        player.getVelocity(),
                        loc.yaw(),
                        loc.pitch(),
                        TeleportTarget.NO_OP
                );
                player.teleportTo(target);

                player.sendMessage(Text.literal("Вы вернулись на точку смерти/спавна!").formatted(Formatting.GREEN), false);
                return 1;
            })
        );
    }
}
