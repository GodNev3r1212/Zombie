package io.GodNev3r.Zombies.system.weapon.ammo;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.event.weapon.WeaponAmmoChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponClipChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponReloadChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class ReloadAmmoSystem implements Listener {
    @EventHandler
    private void onWeaponReloadChange(final WeaponReloadChangeEvent event) {
        if (!event.isComplete()) {
            return;
        }
        final Weapon weapon = event.getWeapon();
        final Component ammoComponent = weapon.getComponent(Weapon.AMMO);
        if (ammoComponent == null) {
            return;
        }
        final int ammo = ammoComponent.getOrDefault(AmmoData.AMMO, 0);
        final int maxClip = weapon.getData().ammo.clip();
        final int clip = ammoComponent.getOrDefault(AmmoData.CLIP, 0);
        final int missingFromClip = maxClip - clip;
        final int addToClip = Math.min(missingFromClip, ammo);
        final int newClip = clip + addToClip;
        final int newAmmo = ammo - addToClip;
        ammoComponent.set(AmmoData.CLIP, newClip);
        ammoComponent.set(AmmoData.AMMO, newAmmo);
        Bukkit.getPluginManager().callEvent(new WeaponClipChangeEvent(weapon, clip, newClip));
        Bukkit.getPluginManager().callEvent(new WeaponAmmoChangeEvent(weapon, ammo, newAmmo));
    }
}
