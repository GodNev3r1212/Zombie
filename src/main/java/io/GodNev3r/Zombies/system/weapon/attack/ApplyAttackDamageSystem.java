package io.GodNev3r.Zombies.system.weapon.attack;

import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import io.GodNev3r.Zombies.weapon.AttackData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class ApplyAttackDamageSystem implements Listener {
    @EventHandler
    private void onPlayerAttackZombie(final PlayerAttackZombieEvent event) {
        final Weapon weapon = event.getWeapon();
        final AttackData attackData = weapon.getData().attack;
        if (attackData == null) {
            return;
        }
        event.setBaseDamage(attackData.damage());
        final double fireMultiplier = weapon.getData().fireZombieDamageMultiplier;
        if (fireMultiplier != 1 && event.getZombie().getType() != null
                && event.getZombie().getData().fireAttack != null) {
            event.applyDamageModifier(fireMultiplier);
        }
        if (attackData.fire()) {
            event.setFire(true);
        }
    }
}
