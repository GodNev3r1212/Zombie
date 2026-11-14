package io.GodNev3r.Zombies.data;

import io.GodNev3r.Zombies.ZombiesPlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;

public record AttributeId<T>(String name, PersistentDataType<?, T> type) {
    public NamespacedKey getKey() {
        return new NamespacedKey(ZombiesPlugin.INSTANCE, name);
    }
}
