package io.GodNev3r.Zombies.zombie;

import io.GodNev3r.Zombies.data.AttributeId;
import io.GodNev3r.Zombies.util.pdc.UuidDataType;

import java.util.UUID;

public record LaserAttackData(double damage) {
    public static final AttributeId<UUID> GUARDIAN = new AttributeId<>("guardian", UuidDataType.INSTANCE);
}
