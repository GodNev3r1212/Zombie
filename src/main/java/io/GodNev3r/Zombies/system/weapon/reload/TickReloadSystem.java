package io.GodNev3r.Zombies.system.weapon.reload;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.ReloadData;
import io.GodNev3r.Zombies.event.weapon.WeaponReloadChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class TickReloadSystem implements Listener {
    @EventHandler
    private void tickReload(final ServerTickEndEvent event) {
        for (final Weapon weapon : ZombiesPlugin.INSTANCE.getWeapons()) {
            final Component reloadComponent = weapon.getComponent(Weapon.RELOAD);
            if (reloadComponent == null) {
                continue;
            }
            final int remainingReload = reloadComponent.getOrDefault(ReloadData.REMAINING_RELOAD, 0);
            if (remainingReload == 0) {
                continue;
            }
            reloadComponent.set(ReloadData.REMAINING_RELOAD, remainingReload - 1);
            Bukkit.getPluginManager().callEvent(new WeaponReloadChangeEvent(weapon, remainingReload, remainingReload - 1));
        }
    }
}
