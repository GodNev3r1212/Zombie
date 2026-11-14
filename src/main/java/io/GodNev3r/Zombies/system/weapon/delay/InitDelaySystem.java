package io.GodNev3r.Zombies.system.weapon.delay;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.DelayData;
import io.GodNev3r.Zombies.event.weapon.WeaponCreateEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class InitDelaySystem implements Listener {
    @EventHandler
    private void onWeaponCreate(final WeaponCreateEvent event) {
        final DelayData delay = event.getData().delay;
        if (delay == null) {
            return;
        }
        final Weapon weapon = event.getWeapon();
        final Component delayComponent = weapon.addComponent(Weapon.DELAY);
        delayComponent.set(DelayData.REMAINING_DELAY, 0);
    }
}
