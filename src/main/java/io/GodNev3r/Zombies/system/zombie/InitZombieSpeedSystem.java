package io.GodNev3r.Zombies.system.zombie;

import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.event.zombie.ZombieSpawnEvent;
import io.GodNev3r.Zombies.zombie.StatStep;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/** Imposta la velocità dello zombie in base al round in cui nasce. */
public final class InitZombieSpeedSystem implements Listener {
    private static final double BABY_ZOMBIE_SPEED_MULTIPLIER = 1.5;

    @EventHandler
    private void onSpawn(final ZombieSpawnEvent event) {
        final int round = event.getZombie().getWorld().getOrDefault(ZombiesWorld.ROUND, 1);
        final StatStep stats = event.getData().getStatsForRound(round);
        if (stats == null) {
            return;
        }
        final Entity entity = event.getZombie().getEntity();
        if (!(entity instanceof final LivingEntity living)) {
            return;
        }
        final AttributeInstance speed = living.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED);
        if (speed == null) {
            return;
        }
        double value = stats.speed();
        // gli zombie bambino hanno già +50% di velocità da Minecraft
        if (entity instanceof final org.bukkit.entity.Zombie zombie && zombie.isBaby()) {
            value /= BABY_ZOMBIE_SPEED_MULTIPLIER;
        }
        speed.setBaseValue(value);
    }
}
