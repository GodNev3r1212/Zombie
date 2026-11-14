package io.GodNev3r.Zombies.system.weapon.delay;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.perk.PlayerPerk;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.DelayData;
import io.GodNev3r.Zombies.event.weapon.WeaponDelayChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponUseEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public final class StartDelayAfterWeaponUseSystem implements Listener {
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void onWeaponUse(final WeaponUseEvent event) {
        final Weapon weapon = event.getWeapon();
        final Component delayComponent = weapon.getComponent(Weapon.DELAY);
        if (delayComponent == null) {
            return;
        }
        final int delay = weapon.getData().delay.delay();
        final int remainingDelay = delayComponent.getOrDefault(DelayData.REMAINING_DELAY, 0);
        final double delayFactor = event.getPlayer().hasPerk(PlayerPerk.QUICK_FIRE) ? 0.75 : 1;
        final int newDelay = (int) (delay * delayFactor);
        delayComponent.set(DelayData.REMAINING_DELAY, newDelay);
        Bukkit.getPluginManager().callEvent(new WeaponDelayChangeEvent(event.getWeapon(), remainingDelay, newDelay));
    }
}
