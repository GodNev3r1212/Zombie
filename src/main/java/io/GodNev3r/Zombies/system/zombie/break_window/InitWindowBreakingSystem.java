package io.GodNev3r.Zombies.system.zombie.break_window;

import io.GodNev3r.Zombies.event.zombie.ZombieSpawnEvent;
import io.GodNev3r.Zombies.zombie.BreakWindowData;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class InitWindowBreakingSystem implements Listener {
    @EventHandler
    private void onZombieSpawn(final ZombieSpawnEvent event) {
        final BreakWindowData data = event.getData().breakWindow;
        if (data == null) {
            return;
        }
        final Zombie zombie = event.getZombie();
        zombie.addComponent(Zombie.BREAK_WINDOW);
    }
}
