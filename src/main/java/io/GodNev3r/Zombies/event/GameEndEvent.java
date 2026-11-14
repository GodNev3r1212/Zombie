package io.GodNev3r.Zombies.event;

import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.util.HandlerListGetter;
import org.bukkit.event.HandlerList;

public final class GameEndEvent extends ZombiesEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    public GameEndEvent(final ZombiesWorld world) {
        super(world);
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
