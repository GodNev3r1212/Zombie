package io.GodNev3r.Zombies.system.weapon.attack;

import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import io.GodNev3r.Zombies.weapon.ChainData;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public final class ChainDamageSystem implements Listener {
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void onAttack(final PlayerAttackZombieEvent event) {
        final ChainData chain = event.getWeapon().getData().chain;
        if (chain == null) {
            return;
        }
        final Entity hit = event.getZombie().getEntity();
        int remaining = chain.maxTargets() - 1;
        for (final Entity nearby : hit.getNearbyEntities(chain.radius(), chain.radius(), chain.radius())) {
            if (remaining <= 0) {
                break;
            }
            if (!(nearby instanceof final LivingEntity living) || !new Zombie(nearby).isZombie()) {
                continue;
            }
            living.setNoDamageTicks(0);
            living.damage(event.getDamage(), event.getPlayer().getBukkit());
            remaining--;
        }
    }
}
