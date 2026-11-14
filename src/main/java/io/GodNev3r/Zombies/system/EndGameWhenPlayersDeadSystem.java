package io.GodNev3r.Zombies.system;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.ZombiesWorld;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class EndGameWhenPlayersDeadSystem implements Listener {
    @EventHandler
    private void onServerTick(final ServerTickEndEvent event) {
        for (final ZombiesWorld world : ZombiesPlugin.INSTANCE.getWorlds()) {
            if (!world.isZombiesWorld()) {
                continue;
            }
            if (!world.getConfig().autoStartStop) {
                continue;
            }
            if (!world.isGameRunning()) {
                continue;
            }
            if (!world.getAlivePlayers().isEmpty()) {
                continue;
            }
            world.sendMessage(Component.text("Partita fallita").color(NamedTextColor.RED));
            world.endGame();
        }
    }
}
