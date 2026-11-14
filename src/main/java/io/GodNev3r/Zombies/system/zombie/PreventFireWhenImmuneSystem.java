package io.GodNev3r.Zombies.system.zombie;

import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public final class PreventFireWhenImmuneSystem implements Listener {
    @EventHandler(priority = EventPriority.HIGH)
    private void onPlayerAttackZombie(final PlayerAttackZombieEvent event) {
        final Zombie zombie = event.getZombie();
        final boolean fireImmune = zombie.getData().fireImmune;
        if (!fireImmune) {
            return;
        }
        event.setFire(false);
    }

    @EventHandler
    private void onEntityDamage(final EntityDamageEvent event) {
        final Zombie zombie = new Zombie(event.getEntity());
        if (!zombie.isZombie()) {
            return;
        }
        final boolean fireImmune = zombie.getData().fireImmune;
        if (!fireImmune) {
            return;
        }
        if (event.getCause() != EntityDamageEvent.DamageCause.FIRE && event.getCause() != EntityDamageEvent.DamageCause.FIRE_TICK) {
            return;
        }
        event.setCancelled(true);
    }
}
