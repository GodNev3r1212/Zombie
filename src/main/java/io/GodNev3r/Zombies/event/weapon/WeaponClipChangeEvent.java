package io.GodNev3r.Zombies.event.weapon;

import io.GodNev3r.Zombies.util.HandlerListGetter;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.HandlerList;

public final class WeaponClipChangeEvent extends WeaponEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    private final int oldClip;
    private final int newClip;

    public WeaponClipChangeEvent(
            final Weapon weapon,
            final int oldClip,
            final int newClip
    ) {
        super(weapon);
        this.oldClip = oldClip;
        this.newClip = newClip;
    }

    public int getOldClip() {
        return oldClip;
    }

    public int getNewClip() {
        return newClip;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
