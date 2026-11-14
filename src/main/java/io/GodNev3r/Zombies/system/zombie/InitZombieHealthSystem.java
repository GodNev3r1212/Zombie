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

public final class InitZombieHealthSystem implements Listener {
    @EventHandler
    private void onSpawn(final ZombieSpawnEvent event) {
        final int round = event.getZombie().getWorld().getOrDefault(ZombiesWorld.ROUND, 1);
        final StatStep stats = event.getData().getStatsForRound(round);
        final int health = stats != null ? stats.health() : event.getData().health;
        if (health == 0) {
            return;
        }
        final Entity entity = event.getZombie().getEntity();
        if (!(entity instanceof final LivingEntity living)) {
            return;
        }
        final AttributeInstance maxHealth = living.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (maxHealth == null) {
            return;
        }
        maxHealth.setBaseValue(health);
        living.setHealth(health);
    }
}
