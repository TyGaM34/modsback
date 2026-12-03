package com.example.backmod;

import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BackLocationManager {
    private static final Map<UUID, PlayerLocation> LOCATIONS = new ConcurrentHashMap<>();

    public static void saveLocation(ServerPlayerEntity player) {
        if (player == null) return;
        LOCATIONS.put(player.getUuid(), new PlayerLocation(
                player.getServerWorld().getRegistryKey(),
                player.getPos(),
                player.getYaw(),
                player.getPitch()
        ));
    }

    public static PlayerLocation getLocation(UUID uuid) {
        return LOCATIONS.get(uuid);
    }
}
