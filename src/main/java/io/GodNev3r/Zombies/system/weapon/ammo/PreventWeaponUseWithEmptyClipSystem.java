package io.GodNev3r.Zombies.system.weapon.ammo;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.event.weapon.WeaponUseEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class PreventWeaponUseWithEmptyClipSystem implements Listener {
    @EventHandler(ignoreCancelled = true)
    private void onWeaponUse(final WeaponUseEvent event) {
        final Weapon weapon = event.getWeapon();
        final Component ammoComponent = weapon.getComponent(Weapon.AMMO);
        if (ammoComponent == null) {
            return;
        }
        final int clip = ammoComponent.getOrDefault(AmmoData.CLIP, 0);
        if (clip == 0) {
            event.setCancelled(true);
        }
    }
}
