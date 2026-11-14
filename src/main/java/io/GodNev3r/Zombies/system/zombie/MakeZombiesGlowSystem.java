package io.GodNev3r.Zombies.system.zombie;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class MakeZombiesGlowSystem implements Listener {
    @EventHandler
    private void onTick(final ServerTickEndEvent event) {
        for (final ZombiesWorld gameWorld : ZombiesPlugin.INSTANCE.getGameWorlds()) {
            final int remainingZombies = gameWorld.getOrDefault(ZombiesWorld.REMAINING_ZOMBIES, 0);
            if (remainingZombies != 0) {
                continue;
            }
            for (final Zombie zombie : gameWorld.getZombies()) {
                final Entity entity = zombie.getEntity();
                if (entity.isGlowing()) {
                    continue;
                }
                entity.setGlowing(true);
            }
        }
    }
}
