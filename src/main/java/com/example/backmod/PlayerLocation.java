package com.example.backmod;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public record PlayerLocation(RegistryKey<World> dimension, Vec3d pos, float yaw, float pitch) {}
