package io.GodNev3r.Zombies.data;

import org.bukkit.persistence.PersistentDataContainer;

@FunctionalInterface
public interface StorageSession {
    PersistentDataContainer getData();

    default void applyChanges() { }
}
