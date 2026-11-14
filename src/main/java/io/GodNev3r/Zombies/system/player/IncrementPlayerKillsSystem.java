package io.GodNev3r.Zombies.system.player;

import io.GodNev3r.Zombies.event.player.PlayerKillZombieEvent;
import io.GodNev3r.Zombies.event.player.PlayerKillsIncrementEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class IncrementPlayerKillsSystem implements Listener {
    @EventHandler
    private void onPlayerKillsZombie(final PlayerKillZombieEvent event) {
        final ZombiesPlayer player = event.getPlayer();
        final int kills = player.getOrDefault(ZombiesPlayer.KILLS, 0);
        player.set(ZombiesPlayer.KILLS, kills + 1);
        Bukkit.getPluginManager().callEvent(new PlayerKillsIncrementEvent(player, kills + 1));
    }
}
