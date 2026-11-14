package io.GodNev3r.Zombies.system;

import io.GodNev3r.Zombies.*;
import io.GodNev3r.Zombies.event.GameEndEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.util.GhostEntities;
import io.GodNev3r.Zombies.zombie.Zombie;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

public final class CleanupAfterGameSystem implements Listener {
    @EventHandler
    private void onGameEnd(final GameEndEvent event) {
        final ZombiesWorld world = event.getWorld();
        final WorldConfig config = world.getConfig();

        for (final Door door : config.doors) {
            door.setOpen(world, false);
        }
        if (config.powerSwitch != null) {
            config.powerSwitch.setActive(world, false);
        }
        for (final Window window : config.windows) {
            window.close(world);
        }

        world.remove(ZombiesWorld.ROUND);
        world.remove(ZombiesWorld.REMAINING_ZOMBIES);
        world.remove(ZombiesWorld.NEXT_ZOMBIE_TIME);
        world.remove(ZombiesWorld.REACHABLE_AREAS);
        world.remove(ZombiesWorld.OPEN_DOORS);
        world.remove(ZombiesWorld.POWER_SWITCH);
        world.remove(ZombiesWorld.DRAGONS_WRATH_USED);
        world.remove(ZombiesWorld.BOSS_SPAWNED);
        world.removeComponent(ZombiesWorld.PERKS_COMPONENT);

        for (final ZombiesPlayer player : world.getPlayers()) {
            player.remove(ZombiesPlayer.GAME_ID);
            player.remove(ZombiesPlayer.GOLD);
            player.remove(ZombiesPlayer.KILLS);
            player.clearPerks();
            final Player playerBukkit = player.getBukkit();
            playerBukkit.setGameMode(GameMode.ADVENTURE);
            playerBukkit.teleport(world.getBukkit().getSpawnLocation());
            playerBukkit.getInventory().clear();
            playerBukkit.setLevel(0);
            playerBukkit.setExp(0);
            playerBukkit.clearActivePotionEffects();
            playerBukkit.setHealth(20);
            playerBukkit.setFoodLevel(20);
            playerBukkit.setFireTicks(0);
        }

        GhostEntities.removeAll(world.getBukkit());
        final List<Zombie> zombies = world.getZombies();
        for (final Zombie zombie : zombies) {
            zombie.getEntity().remove();
        }
    }
}
