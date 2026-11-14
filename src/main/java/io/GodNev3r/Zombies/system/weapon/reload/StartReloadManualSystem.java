package io.GodNev3r.Zombies.system.weapon.reload;

import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.weapon.WeaponReloadChangeEvent;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.ReloadData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public final class StartReloadManualSystem implements Listener {
    @EventHandler
    private void onPlayerInteract(final PlayerInteractEvent event) {
        if (!event.getAction().isRightClick()) {
            return;
        }
        final ZombiesPlayer player = new ZombiesPlayer(event.getPlayer());
        if (!player.getWorld().isGameRunning() || !player.isAlive()) {
            return;
        }
        final Weapon weapon = player.getHeldWeapon();
        if (weapon == null) {
            return;
        }
        final Component reloadComponent = weapon.getComponent(Weapon.RELOAD);
        final Component ammoComponent = weapon.getComponent(Weapon.AMMO);
        if (reloadComponent == null || ammoComponent == null) {
            return;
        }
        final int reload = weapon.getData().reload.reload();
        final int remainingReload = reloadComponent.getOrDefault(ReloadData.REMAINING_RELOAD, 0);
        final int maxClip = weapon.getData().ammo.clip();
        final int clip = ammoComponent.getOrDefault(AmmoData.CLIP, 0);
        final int ammo = ammoComponent.getOrDefault(AmmoData.AMMO, 0);
        if (remainingReload != 0 || clip == maxClip || ammo == 0) {
            return;
        }
        reloadComponent.set(ReloadData.REMAINING_RELOAD, reload);
        Bukkit.getPluginManager().callEvent(new WeaponReloadChangeEvent(weapon, remainingReload, reload));
    }
}
