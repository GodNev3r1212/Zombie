package io.GodNev3r.Zombies.event.player;

import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.util.HandlerListGetter;
import org.bukkit.event.HandlerList;

public final class PlayerGoldChangeEvent extends PlayerEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    private final int oldGold;
    private final int newGold;

    public PlayerGoldChangeEvent(final ZombiesPlayer player, final int oldGold, final int newGold) {
        super(player);
        this.oldGold = oldGold;
        this.newGold = newGold;
    }

    public int getOldGold() {
        return oldGold;
    }

    public int getNewGold() {
        return newGold;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
