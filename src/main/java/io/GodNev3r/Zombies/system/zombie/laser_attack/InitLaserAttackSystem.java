package io.GodNev3r.Zombies.system.zombie.laser_attack;

import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.zombie.ZombieSpawnEvent;
import io.GodNev3r.Zombies.util.GhostEntities;
import io.GodNev3r.Zombies.util.pdc.UuidDataType;
import io.GodNev3r.Zombies.zombie.LaserAttackData;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.entity.Guardian;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.persistence.PersistentDataContainer;

public final class InitLaserAttackSystem implements Listener {
    @EventHandler
    private void onZombieSpawn(final ZombieSpawnEvent event) {
        final Zombie zombie = event.getZombie();
        final ZombiesWorld world = zombie.getWorld();
        final LaserAttackData laserAttack = event.getData().laserAttack;
        if (laserAttack == null) {
            return;
        }
        final Component laserAttackComponent = zombie.addComponent(Zombie.LASER_ATTACK);
        final Guardian guardian = world.getBukkit().spawn(zombie.getEntity().getLocation(), Guardian.class);
        guardian.setSilent(true);
        guardian.setInvulnerable(true);
        guardian.setInvisible(true);
        GhostEntities.mark(guardian);
        final PersistentDataContainer pdc = guardian.getPersistentDataContainer();
        pdc.set(
                LaserAttack.guardianKey(),
                UuidDataType.INSTANCE,
                zombie.getEntity().getUniqueId()
        );
        laserAttackComponent.set(LaserAttackData.GUARDIAN, guardian.getUniqueId());
    }
}
