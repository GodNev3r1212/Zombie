package io.GodNev3r.Zombies.event;

import io.GodNev3r.Zombies.ZombiesWorld;
import org.bukkit.event.Event;

public abstract class ZombiesEvent extends Event {
    private final ZombiesWorld world;

    protected ZombiesEvent(final ZombiesWorld world) {
        this.world = world;
    }

    public ZombiesWorld getWorld() {
        return world;
    }
}
