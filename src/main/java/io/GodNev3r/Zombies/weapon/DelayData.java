package io.GodNev3r.Zombies.weapon;

import io.GodNev3r.Zombies.data.AttributeId;
import org.bukkit.persistence.PersistentDataType;

public record DelayData(int delay) {
    public static final AttributeId<Integer> REMAINING_DELAY = new AttributeId<>("remaining_delay", PersistentDataType.INTEGER);
}
