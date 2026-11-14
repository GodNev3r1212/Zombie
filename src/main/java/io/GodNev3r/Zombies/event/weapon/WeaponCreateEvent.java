package io.GodNev3r.Zombies.event.weapon;

import io.GodNev3r.Zombies.util.HandlerListGetter;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.WeaponData;
import org.bukkit.event.HandlerList;

public final class WeaponCreateEvent extends WeaponEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    private final WeaponData data;

    public WeaponCreateEvent(final Weapon weapon, final WeaponData data) {
        super(weapon);
        this.data = data;
    }

    public WeaponData getData() {
        return data;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
