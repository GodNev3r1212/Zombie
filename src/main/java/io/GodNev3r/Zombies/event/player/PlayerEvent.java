package io.GodNev3r.Zombies.event.player;

import io.GodNev3r.Zombies.event.ZombiesEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;

public abstract class PlayerEvent extends ZombiesEvent {
    private final ZombiesPlayer player;

    public PlayerEvent(final ZombiesPlayer player) {
        super(player.getWorld());
        this.player = player;
    }

    public ZombiesPlayer getPlayer() {
        return player;
    }
}
