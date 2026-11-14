package io.GodNev3r.Zombies.system;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.SpawnRate;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.event.StartRoundEvent;
import io.GodNev3r.Zombies.zombie.Zombie;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class StartNextRoundSystem implements Listener {
    @EventHandler
    private void onServerTick(final ServerTickEndEvent event) {
        for (final ZombiesWorld world : ZombiesPlugin.INSTANCE.getGameWorlds()) {
            final List<Zombie> zombies = world.getZombies();
            if (!zombies.isEmpty()) {
                continue;
            }
            final int currentRound = world.getOrDefault(ZombiesWorld.ROUND, 1);
            if (currentRound < 1 || currentRound > SpawnRate.SPAWN_RATES.size()) {
                world.endGame();
                continue;
            }
            final SpawnRate currentSpawnRate = SpawnRate.SPAWN_RATES.get(currentRound - 1);
            final int remainingZombies = world.getOrDefault(ZombiesWorld.REMAINING_ZOMBIES, 0);
            final boolean bossSpawned = world.getOrDefault(ZombiesWorld.BOSS_SPAWNED, false);
            if (remainingZombies > 0 || (currentSpawnRate.boss() != null && !bossSpawned)) {
                continue;
            }
            final int nextRound = currentRound + 1;
            if (nextRound > SpawnRate.SPAWN_RATES.size()) {
                world.sendMessage(Component.text("Vittoria! Avete sconfitto tutti i " + SpawnRate.SPAWN_RATES.size() + " round!").color(NamedTextColor.GOLD));
                world.endGame();
                continue;
            }
            final SpawnRate spawnRate = SpawnRate.SPAWN_RATES.get(nextRound - 1);
            world.set(ZombiesWorld.ROUND, nextRound);
            world.set(ZombiesWorld.NEXT_ZOMBIE_TIME, spawnRate.spawnDelay());
            world.set(ZombiesWorld.REMAINING_ZOMBIES, spawnRate.getNumberOfZombies());
            world.set(ZombiesWorld.BOSS_SPAWNED, false);
            world.sendMessage(Component.text("Round " + nextRound));
            Bukkit.getPluginManager().callEvent(new StartRoundEvent(world, currentRound + 1));
        }
    }
}
