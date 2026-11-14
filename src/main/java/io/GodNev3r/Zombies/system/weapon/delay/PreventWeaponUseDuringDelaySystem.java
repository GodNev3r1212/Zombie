package io.GodNev3r.Zombies.system.weapon.delay;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.DelayData;
import io.GodNev3r.Zombies.event.weapon.WeaponUseEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class PreventWeaponUseDuringDelaySystem implements Listener {
    @EventHandler(ignoreCancelled = true)
    private void preventWeaponUseDuringDelay(final WeaponUseEvent event) {
        final Weapon weapon = event.getWeapon();
        final Component delayComponent = weapon.getComponent(Weapon.DELAY);
        if (delayComponent == null) {
            return;
        }
        final int remainingDelay = delayComponent.getOrDefault(DelayData.REMAINING_DELAY, 0);
        if (remainingDelay > 0) {
            event.setCancelled(true);
        }
    }
}
