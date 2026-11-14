package io.GodNev3r.Zombies.system.weapon.ammo;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.event.weapon.WeaponAmmoChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponClipChangeEvent;
import io.GodNev3r.Zombies.system.weapon.RenderWeaponLoreSystem;
import io.GodNev3r.Zombies.event.weapon.WeaponLoreRenderEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class RenderAmmoLoreSystem implements Listener {
    @EventHandler
    private void onWeaponAmmoChange(final WeaponAmmoChangeEvent event) {
        RenderWeaponLoreSystem.renderLore(event.getWeapon());
    }

    @EventHandler
    private void onWeaponClipChange(final WeaponClipChangeEvent event) {
        RenderWeaponLoreSystem.renderLore(event.getWeapon());
    }

    @EventHandler
    private void onWeaponLoreRender(final WeaponLoreRenderEvent event) {
        final Weapon weapon = event.getWeapon();
        final Component component = weapon.getComponent(Weapon.AMMO);
        if (component == null) {
            return;
        }
        final int maxAmmo = weapon.getData().ammo.ammo();
        final int ammo = component.getOrDefault(AmmoData.AMMO, 0);
        final int maxClip = weapon.getData().ammo.clip();
        final int clip = component.getOrDefault(AmmoData.CLIP, 0);
        event.addLore(WeaponLoreRenderEvent.Part.AMMO, List.of(
                new WeaponLoreRenderEvent.Entry("Munizioni", ammo + " / " + maxAmmo),
                new WeaponLoreRenderEvent.Entry("Caricatore", clip + " / " + maxClip)
        ));
    }
}
