package io.GodNev3r.Zombies.system.weapon.reload;

import io.GodNev3r.Zombies.event.weapon.WeaponLoreRenderEvent;
import io.GodNev3r.Zombies.weapon.ReloadData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class RenderReloadLoreSystem implements Listener {
    @EventHandler
    private void onWeaponLoreRender(final WeaponLoreRenderEvent event) {
        final Weapon weapon = event.getWeapon();
        final ReloadData reloadData = weapon.getData().reload;
        if (reloadData == null) {
            return;
        }
        event.addLore(WeaponLoreRenderEvent.Part.RELOAD, List.of(
                new WeaponLoreRenderEvent.Entry("Ricarica", "%.1fs".formatted(reloadData.reload() / 20.0))
        ));
    }
}
