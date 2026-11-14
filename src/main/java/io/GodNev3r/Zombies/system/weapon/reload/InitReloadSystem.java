package io.GodNev3r.Zombies.system.weapon.reload;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.event.weapon.WeaponCreateEvent;
import io.GodNev3r.Zombies.weapon.ReloadData;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class InitReloadSystem implements Listener {
    @EventHandler
    private void onWeaponCreate(final WeaponCreateEvent event) {
        final ReloadData reload = event.getData().reload;
        if (reload == null) {
            return;
        }
        final Weapon weapon = event.getWeapon();
        final Component reloadComponent = weapon.addComponent(Weapon.RELOAD);
        reloadComponent.set(ReloadData.REMAINING_RELOAD, 0);
    }
}
