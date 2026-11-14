package io.GodNev3r.Zombies.data;

import io.GodNev3r.Zombies.ZombiesPlugin;
import org.bukkit.NamespacedKey;

public record ComponentId(String name) {
    public NamespacedKey getKey() {
        return new NamespacedKey(ZombiesPlugin.INSTANCE, name);
    }
}
