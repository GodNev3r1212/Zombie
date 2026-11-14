package io.GodNev3r.Zombies.weapon;

import io.GodNev3r.Zombies.data.AttributeId;
import org.bukkit.persistence.PersistentDataType;

public record AmmoData(int ammo, int clip) {
    public static final AttributeId<Integer> AMMO = new AttributeId<>("ammo", PersistentDataType.INTEGER);
    public static final AttributeId<Integer> CLIP = new AttributeId<>("clip", PersistentDataType.INTEGER);
}
