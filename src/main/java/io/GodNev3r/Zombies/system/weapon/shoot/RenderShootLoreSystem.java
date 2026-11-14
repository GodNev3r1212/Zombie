package io.GodNev3r.Zombies.system.weapon.shoot;

import io.GodNev3r.Zombies.event.weapon.WeaponLoreRenderEvent;
import io.GodNev3r.Zombies.weapon.ShootData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class RenderShootLoreSystem implements Listener {
    @EventHandler
    private void onWeaponLoreRender(final WeaponLoreRenderEvent event) {
        final Weapon weapon = event.getWeapon();
        final ShootData shootData = weapon.getData().shoot;
        if (shootData == null) {
            return;
        }
        event.addLore(WeaponLoreRenderEvent.Part.SHOOT, List.of(
                new WeaponLoreRenderEvent.Entry("Proiettili", Integer.toString(shootData.bullets())),
                new WeaponLoreRenderEvent.Entry("Precisione", Math.round(shootData.precision() * 100) + "%")
        ));
    }
}
