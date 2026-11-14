package io.GodNev3r.Zombies.system.weapon.ammo;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.event.weapon.WeaponCreateEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class InitAmmoSystem implements Listener {
    @EventHandler
    private void onWeaponCreate(final WeaponCreateEvent event) {
        final AmmoData data = event.getData().ammo;
        if (data == null) {
            return;
        }
        final Weapon weapon = event.getWeapon();
        weapon.getItem().setAmount(data.clip());
        final Component ammoComponent = weapon.addComponent(Weapon.AMMO);
        ammoComponent.set(AmmoData.AMMO, data.ammo());
        ammoComponent.set(AmmoData.CLIP, data.clip());
    }
}
