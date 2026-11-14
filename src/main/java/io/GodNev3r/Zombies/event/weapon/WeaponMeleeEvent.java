package io.GodNev3r.Zombies.event.weapon;

import io.GodNev3r.Zombies.weapon.Weapon;

public final class WeaponMeleeEvent extends WeaponUseEvent {
    public WeaponMeleeEvent(final Weapon weapon) {
        super(weapon);
    }
}
