package io.GodNev3r.Zombies.system.weapon.melee;

import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponMeleeEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.weapon.MeleeData;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.zombie.Zombie;
import io.papermc.paper.event.player.PrePlayerAttackEntityEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class AttackMeleeSystem implements Listener {
    @EventHandler
    private void onPlayerAttackEntity(final PrePlayerAttackEntityEvent event) {
        final ZombiesPlayer player = new ZombiesPlayer(event.getPlayer());
        if (!player.getWorld().isGameRunning() || !player.isAlive()) {
            return;
        }
        final Weapon weapon = player.getHeldWeapon();
        if (weapon == null) {
            return;
        }
        final MeleeData meleeData = weapon.getData().melee;
        if (meleeData == null) {
            return;
        }
        if (!new WeaponMeleeEvent(weapon).callEvent()) {
            return;
        }
        final Entity entity = player.getBukkit().getTargetEntity((int) meleeData.range());
        if (entity == null) {
            return;
        }
        final Zombie zombie = new Zombie(entity);
        if (!zombie.isZombie()) {
            return;
        }
        Bukkit.getPluginManager().callEvent(new PlayerAttackZombieEvent(weapon, zombie));
    }
}
