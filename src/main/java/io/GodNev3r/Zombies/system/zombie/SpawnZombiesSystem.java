package io.GodNev3r.Zombies.system.zombie;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.*;
import io.GodNev3r.Zombies.zombie.ZombieType;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.random.RandomGenerator;

public final class SpawnZombiesSystem implements Listener {
    @EventHandler
    private void onServerTick(final ServerTickEndEvent event) {
        for (final ZombiesWorld world : ZombiesPlugin.INSTANCE.getGameWorlds()) {
            final int round = world.getOrDefault(ZombiesWorld.ROUND, 1);
            final int nextZombieTime = world.getOrDefault(ZombiesWorld.NEXT_ZOMBIE_TIME, 0);
            if (nextZombieTime > 0) {
                world.set(ZombiesWorld.NEXT_ZOMBIE_TIME, nextZombieTime - 1);
                continue;
            }
            if (round < 1 || round > SpawnRate.SPAWN_RATES.size()) {
                continue;
            }
            final SpawnRate spawnRate = SpawnRate.SPAWN_RATES.get(round - 1);
            final Location spawnPoint = world.getNextZombieSpawnPoint();
            if (spawnPoint == null) {
                continue;
            }
            final ZombieType type = getNextZombie(world);
            if (type == null) {
                continue;
            }
            world.spawnZombie(spawnPoint, type);
            world.set(ZombiesWorld.NEXT_ZOMBIE_TIME, spawnRate.spawnDelay());
        }
    }

    private ZombieType getNextZombie(final ZombiesWorld world) {
        final int remainingZombies = world.getOrDefault(ZombiesWorld.REMAINING_ZOMBIES, 0);
        final int round = world.getOrDefault(ZombiesWorld.ROUND, 1);
        if (remainingZombies == 0) {
            return null;
        }
        final List<ZombieType> types = new ArrayList<>();
        SpawnRate.SPAWN_RATES.get(round - 1).zombies().forEach((type, count) -> {
            for (int i = 0; i < count; i++) {
                types.add(type);
            }
        });
        if (types.isEmpty()) {
            return null;
        }
        final RandomGenerator rnd = ThreadLocalRandom.current();
        final ZombieType nextZombieType = types.get(rnd.nextInt(types.size()));
        world.set(ZombiesWorld.REMAINING_ZOMBIES, remainingZombies - 1);
        return nextZombieType;
    }
}
