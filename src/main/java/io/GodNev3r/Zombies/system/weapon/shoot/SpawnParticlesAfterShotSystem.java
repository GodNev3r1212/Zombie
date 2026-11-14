package io.GodNev3r.Zombies.system.weapon.shoot;

import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.event.weapon.WeaponShootEvent;
import io.GodNev3r.Zombies.weapon.ShootParticleData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.util.Vector;

public final class SpawnParticlesAfterShotSystem implements Listener {
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void onWeaponShoot(final WeaponShootEvent event) {
        final ZombiesPlayer player = event.getPlayer();
        final Weapon weapon = event.getWeapon();
        final ShootParticleData shootParticleData = weapon.getData().shootParticle;
        if (shootParticleData == null) {
            return;
        }
        for (final WeaponShootEvent.Bullet bullet : event.getBullets()) {
            final Vector direction = bullet.direction().clone();
            final Vector directionWithDistance = direction.multiply(shootParticleData.spacing());
            final Location particleLocation = player.getBukkit().getEyeLocation().add(directionWithDistance);
            for (int i = 0; i < shootParticleData.count(); i++) {
                player.getWorld().getBukkit().spawnParticle(shootParticleData.particle(), particleLocation, 1, 0, 0, 0, 0);
                particleLocation.add(directionWithDistance);
                if (!particleLocation.getBlock().getType().isEmpty()) {
                    break;
                }
            }
        }
    }
}
