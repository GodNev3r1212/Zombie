package io.GodNev3r.Zombies.event.player;

import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.util.HandlerListGetter;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.event.HandlerList;

public final class PlayerKillZombieEvent extends PlayerEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    private final Zombie zombie;

    public PlayerKillZombieEvent(final ZombiesPlayer player, final Zombie zombie) {
        super(player);
        this.zombie = zombie;
    }

    public Zombie getZombie() {
        return zombie;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
