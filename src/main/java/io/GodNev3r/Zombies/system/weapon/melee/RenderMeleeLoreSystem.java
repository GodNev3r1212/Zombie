package io.GodNev3r.Zombies.system.weapon.melee;

import io.GodNev3r.Zombies.event.weapon.WeaponLoreRenderEvent;
import io.GodNev3r.Zombies.weapon.MeleeData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class RenderMeleeLoreSystem implements Listener {
    @EventHandler
    private void onWeaponRenderLore(final WeaponLoreRenderEvent event) {
        final Weapon weapon = event.getWeapon();
        final MeleeData meleeData = weapon.getData().melee;
        if (meleeData == null) {
            return;
        }
        event.addLore(WeaponLoreRenderEvent.Part.MELEE, List.of(
                new WeaponLoreRenderEvent.Entry("Raggio", "%.1f".formatted(meleeData.range()))
        ));
    }
}
