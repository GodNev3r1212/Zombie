package io.GodNev3r.Zombies.system.weapon.reload;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.weapon.WeaponClipChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponReloadChangeEvent;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.ReloadData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class StartReloadAutoSystem implements Listener {
    @EventHandler
    private void onWeaponClipChange(final WeaponClipChangeEvent event) {
        if (event.getNewClip() != 0) {
            return;
        }
        final Weapon weapon = event.getWeapon();
        final Component ammoComponent = weapon.getComponent(Weapon.AMMO);
        if (ammoComponent == null) {
            return;
        }
        final int ammo = ammoComponent.getOrDefault(AmmoData.AMMO, 0);
        if (ammo == 0) {
            return;
        }
        final Component reloadComponent = weapon.getComponent(Weapon.RELOAD);
        if (reloadComponent == null) {
            return;
        }
        final int reload = weapon.getData().reload.reload();
        final int remainingReload = reloadComponent.getOrDefault(ReloadData.REMAINING_RELOAD, 0);
        reloadComponent.set(ReloadData.REMAINING_RELOAD, reload);
        Bukkit.getPluginManager().callEvent(new WeaponReloadChangeEvent(event.getWeapon(), remainingReload, reload));
    }
}
