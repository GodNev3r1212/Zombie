package io.GodNev3r.Zombies.system.zombie.laser_attack;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.util.GhostEntities;
import io.GodNev3r.Zombies.util.pdc.UuidDataType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Guardian;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.UUID;

/** Tiene ogni guardian invisibile all'altezza della testa del suo zombie. */
public final class MoveLaserAttackGuardianSystem implements Listener {
    @EventHandler
    private void onTick(final ServerTickEndEvent event) {
        for (final UUID guardianUuid : GhostEntities.trackedSnapshot()) {
            final Entity guardianEntity = Bukkit.getEntity(guardianUuid);
            if (!(guardianEntity instanceof final Guardian guardian) || !guardian.isValid()) {
                continue;
            }
            final UUID zombieUuid = guardian.getPersistentDataContainer()
                    .get(LaserAttack.guardianKey(), UuidDataType.INSTANCE);
            if (zombieUuid == null) {
                continue;
            }
            final Entity zombie = Bukkit.getEntity(zombieUuid);
            // se lo zombie non c'è più ci pensa RemoveLaserAttackGuardianSystem
            if (zombie == null || !zombie.isValid()) {
                continue;
            }
            final Location zombieHead = zombie instanceof final LivingEntity living
                    ? living.getEyeLocation()
                    : zombie.getLocation();
            if (!zombieHead.getWorld().equals(guardian.getWorld())) {
                continue;
            }
            guardian.teleport(zombieHead);
        }
    }
}
