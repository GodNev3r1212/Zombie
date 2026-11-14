package io.GodNev3r.Zombies.system.weapon.delay;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.DelayData;
import io.GodNev3r.Zombies.event.weapon.WeaponDelayChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class TickDelaySystem implements Listener {
    @EventHandler
    private void onServerTick(final ServerTickEndEvent event) {
        for (final Weapon weapon : ZombiesPlugin.INSTANCE.getWeapons()) {
            final Component delayComponent = weapon.getComponent(Weapon.DELAY);
            if (delayComponent == null) {
                continue;
            }
            final int remainingDelay = delayComponent.getOrDefault(DelayData.REMAINING_DELAY, 0);
            if (remainingDelay == 0) {
                continue;
            }
            delayComponent.set(DelayData.REMAINING_DELAY, remainingDelay - 1);
            Bukkit.getPluginManager().callEvent(new WeaponDelayChangeEvent(weapon, remainingDelay, remainingDelay - 1));
        }
    }
}
