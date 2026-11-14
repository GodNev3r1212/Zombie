package io.GodNev3r.Zombies.system.zombie.laser_attack;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.util.GhostEntities;
import io.GodNev3r.Zombies.util.pdc.UuidDataType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Guardian;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.UUID;

/** Rimuove i guardian dei laser il cui zombie è morto o scomparso, senza scorrere tutte le entità del mondo. */
public final class RemoveLaserAttackGuardianSystem implements Listener {
    private static final int PRUNE_INTERVAL_TICKS = 20;

    private int ticks;

    @EventHandler
    private void onTick(final ServerTickEndEvent event) {
        for (final UUID guardianUuid : GhostEntities.trackedSnapshot()) {
            final Entity entity = Bukkit.getEntity(guardianUuid);
            if (!(entity instanceof final Guardian guardian)) {
                continue;
            }
            final UUID zombieUuid = guardian.getPersistentDataContainer()
                    .get(LaserAttack.guardianKey(), UuidDataType.INSTANCE);
            if (zombieUuid == null) {
                continue;
            }
            final Entity zombie = Bukkit.getEntity(zombieUuid);
            if (zombie != null && zombie.isValid()) {
                continue;
            }
            guardian.remove();
            GhostEntities.untrack(guardianUuid);
        }
        if (++ticks >= PRUNE_INTERVAL_TICKS) {
            ticks = 0;
            GhostEntities.pruneStale();
        }
    }
}
