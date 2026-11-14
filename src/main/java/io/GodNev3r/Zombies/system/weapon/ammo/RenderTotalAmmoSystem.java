package io.GodNev3r.Zombies.system.weapon.ammo;

import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.event.weapon.WeaponAmmoChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponClipChangeEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemHeldEvent;

public final class RenderTotalAmmoSystem implements Listener {
    @EventHandler
    private void onPlayerItemHeld(final PlayerItemHeldEvent event) {
        final ZombiesPlayer player = new ZombiesPlayer(event.getPlayer());
        final ZombiesWorld world = player.getWorld();
        if (!world.isGameRunning() || !player.isAlive()) {
            return;
        }
        renderTotalAmmo(new ZombiesPlayer(event.getPlayer()), event.getNewSlot());
    }

    @EventHandler
    private void onWeaponClipChange(final WeaponClipChangeEvent event) {
        renderTotalAmmo(event.getPlayer());
    }

    @EventHandler
    private void onWeaponAmmoChange(final WeaponAmmoChangeEvent event) {
        renderTotalAmmo(event.getPlayer());
    }

    private void renderTotalAmmo(final ZombiesPlayer player) {
        renderTotalAmmo(player, player.getBukkit().getInventory().getHeldItemSlot());
    }

    private void renderTotalAmmo(final ZombiesPlayer player, final int slot) {
        final Weapon weapon = player.getWeapon(slot);
        if (weapon == null) {
            player.getBukkit().setLevel(0);
            return;
        }
        final Component ammoComponent = weapon.getComponent(Weapon.AMMO);
        if (ammoComponent == null) {
            player.getBukkit().setLevel(0);
            return;
        }
        final int ammo = ammoComponent.getOrDefault(AmmoData.AMMO, 0);
        final int clip = ammoComponent.getOrDefault(AmmoData.CLIP, 0);
        final int totalAmmo = ammo + clip;
        player.getBukkit().setLevel(totalAmmo);
    }
}
