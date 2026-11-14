package io.GodNev3r.Zombies.event.weapon;

import io.GodNev3r.Zombies.util.HandlerListGetter;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.HandlerList;

public class WeaponAmmoChangeEvent extends WeaponEvent {
    public static final HandlerList HANDLERS = new HandlerList();

    @HandlerListGetter
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    private final int oldAmmo;
    private final int newAmmo;

    public WeaponAmmoChangeEvent(
            final Weapon weapon,
            final int oldAmmo,
            final int newAmmo
    ) {
        super(weapon);
        this.oldAmmo = oldAmmo;
        this.newAmmo = newAmmo;
    }

    public int getOldAmmo() {
        return oldAmmo;
    }

    public int getNewAmmo() {
        return newAmmo;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
