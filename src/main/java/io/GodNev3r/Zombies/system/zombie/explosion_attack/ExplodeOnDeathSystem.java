package io.GodNev3r.Zombies.system.zombie.explosion_attack;

import io.GodNev3r.Zombies.zombie.ExplosionAttackData;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public final class ExplodeOnDeathSystem implements Listener {
    @EventHandler
    private void onEntityDeath(final EntityDeathEvent event) {
        final Zombie zombie = new Zombie(event.getEntity());
        if (!zombie.isZombie()) {
            return;
        }
        final ExplosionAttackData explosionAttackData = zombie.getData().explosionAttack;
        if (explosionAttackData == null) {
            return;
        }
        final boolean explodeOnDeath = explosionAttackData.onDeath();
        if (!explodeOnDeath) {
            return;
        }
        ZombieExplosion.explode(zombie, explosionAttackData);
    }
}
