package io.GodNev3r.Zombies.system.perk.player;

import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import io.GodNev3r.Zombies.perk.PlayerPerk;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class RunFrozenBulletsPerkSystem implements Listener {
    @EventHandler
    private void onPlayerAttacksZombie(final PlayerAttackZombieEvent event) {
        final ZombiesPlayer player = event.getPlayer();
        if (!player.hasPerk(PlayerPerk.FROZEN_BULLETS)) {
            return;
        }
        event.setFreeze(true);
    }
}
