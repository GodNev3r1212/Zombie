package io.GodNev3r.Zombies.system.zombie;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.SpawnRate;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.ZombiesWorld;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class SpawnBossSystem implements Listener {
    @EventHandler
    private void onTick(final ServerTickEndEvent event) {
        for (final ZombiesWorld gameWorld : ZombiesPlugin.INSTANCE.getGameWorlds()) {
            final int currentRound = gameWorld.getOrDefault(ZombiesWorld.ROUND, 1);
            if (currentRound < 1 || currentRound > SpawnRate.SPAWN_RATES.size()) {
                continue;
            }
            final SpawnRate currentSpawnRate = SpawnRate.SPAWN_RATES.get(currentRound - 1);
            if (currentSpawnRate.boss() == null) {
                continue;
            }
            final int remainingZombies = gameWorld.getOrDefault(ZombiesWorld.REMAINING_ZOMBIES, 0);
            if (remainingZombies > currentSpawnRate.getNumberOfZombies() / 2) {
                continue;
            }
            final boolean bossSpawned = gameWorld.getOrDefault(ZombiesWorld.BOSS_SPAWNED, false);
            if (bossSpawned) {
                continue;
            }
            final Location spawnPoint = gameWorld.getNextZombieSpawnPoint();
            if (spawnPoint == null) {
                continue;
            }
            gameWorld.spawnZombie(spawnPoint, currentSpawnRate.boss());
            final String bossName = currentSpawnRate.boss().name().replace('_', ' ');
            gameWorld.sendMessage(Component.text(bossName + " è apparso!").color(NamedTextColor.RED));
            gameWorld.set(ZombiesWorld.BOSS_SPAWNED, true);
        }
    }
}
