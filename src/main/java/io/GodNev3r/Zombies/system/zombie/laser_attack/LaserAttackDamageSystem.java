package io.GodNev3r.Zombies.system.zombie.laser_attack;

import io.GodNev3r.Zombies.util.pdc.UuidDataType;
import io.GodNev3r.Zombies.zombie.LaserAttackData;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Guardian;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.persistence.PersistentDataContainer;

import java.util.UUID;

public final class LaserAttackDamageSystem implements Listener {
    @EventHandler
    private void onEntityDamage(final EntityDamageByEntityEvent event) {
        final Entity damager = event.getDamager();
        if (!(damager instanceof final Guardian guardian)) {
            return;
        }
        final PersistentDataContainer pdc = guardian.getPersistentDataContainer();
        final UUID zombieUuid = pdc.get(LaserAttack.guardianKey(), UuidDataType.INSTANCE);
        if (zombieUuid == null) {
            return;
        }
        final Entity zombieEntity = damager.getWorld().getEntity(zombieUuid);
        if (zombieEntity == null) {
            return;
        }
        final Zombie zombie = new Zombie(zombieEntity);
        if (!zombie.isZombie()) {
            return;
        }
        final LaserAttackData laserAttackData = zombie.getData().laserAttack;
        if (laserAttackData == null) {
            return;
        }
        event.setDamage(laserAttackData.damage());
    }
}
