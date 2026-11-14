package io.GodNev3r.Zombies.system.perk.global;

import io.GodNev3r.Zombies.ZombiesPlugin;
import org.bukkit.NamespacedKey;

final class PerkItem {
    static NamespacedKey getRemainingTimeKey() {
        return new NamespacedKey(ZombiesPlugin.INSTANCE, "perk_remaining_time");
    }

    static NamespacedKey getPerkNameKey() {
        return new NamespacedKey(ZombiesPlugin.INSTANCE, "perk_name");
    }
}
