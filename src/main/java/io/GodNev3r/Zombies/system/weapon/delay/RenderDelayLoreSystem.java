package io.GodNev3r.Zombies.system.weapon.delay;

import io.GodNev3r.Zombies.event.weapon.WeaponLoreRenderEvent;
import io.GodNev3r.Zombies.weapon.DelayData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class RenderDelayLoreSystem implements Listener {
    @EventHandler
    private void onWeaponRenderLore(final WeaponLoreRenderEvent event) {
        final Weapon weapon = event.getWeapon();
        final DelayData delayData = weapon.getData().delay;
        if (delayData == null) {
            return;
        }
        event.addLore(WeaponLoreRenderEvent.Part.DELAY, List.of(
                new WeaponLoreRenderEvent.Entry("Ritardo", "%.1f".formatted(delayData.delay() / 20.0))
        ));
    }
}
