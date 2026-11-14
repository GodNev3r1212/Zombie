package io.GodNev3r.Zombies.system.perk.global;

import io.GodNev3r.Zombies.perk.GlobalPerk;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.perk.PlayerPickupPerkItemEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponAmmoChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponClipChangeEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.weapon.AmmoData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class PerformMaxAmmoPerkSystem implements Listener {
    @EventHandler
    private void onPlayerPickupPerk(final PlayerPickupPerkItemEvent event) {
        final ZombiesPlayer player = event.getPlayer();
        final ZombiesWorld world = player.getWorld();
        final GlobalPerk perk = event.getPerk();
        if (perk != GlobalPerk.MAX_AMMO) {
            return;
        }
        for (final ZombiesPlayer otherPlayer : world.getAlivePlayers()) {
            for (final Weapon weapon : otherPlayer.getWeapons()) {
                final AmmoData ammoData = weapon.getData().ammo;
                if (ammoData == null) {
                    continue;
                }
                final Component ammoComponent = weapon.getComponent(Weapon.AMMO);
                if (ammoComponent == null) {
                    continue;
                }
                final int oldClip = ammoComponent.getOrDefault(AmmoData.CLIP, 0);
                final int oldAmmo = ammoComponent.getOrDefault(AmmoData.AMMO, 0);
                ammoComponent.set(AmmoData.CLIP, ammoData.clip());
                ammoComponent.set(AmmoData.AMMO, ammoData.ammo());
                Bukkit.getPluginManager().callEvent(new WeaponClipChangeEvent(weapon, oldClip, ammoData.clip()));
                Bukkit.getPluginManager().callEvent(new WeaponAmmoChangeEvent(weapon, oldAmmo, ammoData.ammo()));
            }
        }
    }
}
