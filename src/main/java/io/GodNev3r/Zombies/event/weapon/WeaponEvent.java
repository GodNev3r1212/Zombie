package io.GodNev3r.Zombies.event.weapon;

import io.GodNev3r.Zombies.event.ZombiesEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.weapon.Weapon;

public abstract class WeaponEvent extends ZombiesEvent {
    private final Weapon weapon;

    protected WeaponEvent(final Weapon weapon) {
        super(weapon.getWorld());
        this.weapon = weapon;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public ZombiesPlayer getPlayer() {
        return weapon.getPlayer();
    }
}
