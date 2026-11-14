package io.GodNev3r.Zombies.weapon;

import io.GodNev3r.Zombies.data.AttributeId;
import org.bukkit.persistence.PersistentDataType;

public record ReloadData(int reload) {
    public static final AttributeId<Integer> REMAINING_RELOAD = new AttributeId<>("remaining_reload", PersistentDataType.INTEGER);
}
