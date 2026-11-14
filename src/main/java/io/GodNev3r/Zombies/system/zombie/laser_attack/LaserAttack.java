package io.GodNev3r.Zombies.system.zombie.laser_attack;

import io.GodNev3r.Zombies.ZombiesPlugin;
import org.bukkit.NamespacedKey;

final class LaserAttack {
    static final String GUARDIAN_ZOMBIE_KEY = "guardian_owner_zombie";

    private static NamespacedKey guardianKey;

    private LaserAttack() { }

    /** Chiave creata una volta sola: evita di allocarne una nuova a ogni tick per ogni guardian. */
    static NamespacedKey guardianKey() {
        if (guardianKey == null) {
            guardianKey = new NamespacedKey(ZombiesPlugin.INSTANCE, GUARDIAN_ZOMBIE_KEY);
        }
        return guardianKey;
    }
}
