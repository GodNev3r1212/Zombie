package io.GodNev3r.Zombies.event.zombie;

import io.GodNev3r.Zombies.util.HandlerListGetter;
import io.GodNev3r.Zombies.zombie.Zombie;
import io.GodNev3r.Zombies.zombie.ZombieData;
import org.bukkit.event.HandlerList;

public final class ZombieSpawnEvent extends ZombieEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    private final ZombieData data;

    public ZombieSpawnEvent(final Zombie zombie, final ZombieData data) {
        super(zombie);
        this.data = data;
    }

    public ZombieData getData() {
        return data;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
