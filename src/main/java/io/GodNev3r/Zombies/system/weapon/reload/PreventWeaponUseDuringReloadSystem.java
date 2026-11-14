package io.GodNev3r.Zombies.system.weapon.reload;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.event.weapon.WeaponUseEvent;
import io.GodNev3r.Zombies.weapon.ReloadData;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class PreventWeaponUseDuringReloadSystem implements Listener {
    @EventHandler(ignoreCancelled = true)
    private void onWeaponUse(final WeaponUseEvent event) {
        final Weapon weapon = event.getWeapon();
        final Component reloadComponent = weapon.getComponent(Weapon.RELOAD);
        if (reloadComponent == null) {
            return;
        }
        final int remainingReload = reloadComponent.getOrDefault(ReloadData.REMAINING_RELOAD, 0);
        if (remainingReload > 0) {
            event.setCancelled(true);
        }
    }
}
