package io.GodNev3r.Zombies.menu;

import io.GodNev3r.Zombies.PlayerCancellation;
import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.event.player.PlayerCancelCommandEvent;
import io.GodNev3r.Zombies.util.EntityPosition;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

import java.util.function.Consumer;

public final class EntityPositionSelection implements Listener {
    public static void open(
            final Player player,
            final Component title,
            final Runnable cancelCallback,
            final Consumer<? super EntityPosition> callback
    ) {
        if (!player.isConnected()) {
            return;
        }

        new EntityPositionSelection(player, title, cancelCallback, callback).start();
    }

    private final Player player;
    private final Component title;
    private final Runnable cancelCallback;
    private final Consumer<? super EntityPosition> callback;

    private EntityPositionSelection(
            final Player player,
            final Component title,
            final Runnable cancelCallback,
            final Consumer<? super EntityPosition> callback
    ) {
        this.player = player;
        this.title = title;
        this.cancelCallback = cancelCallback;
        this.callback = callback;
    }

    private void start() {
        player.showTitle(Title.title(title, Component.text("Spostati in una nuova posizione e premi ").append(Component.keybind("key.swapOffhand"))));
        player.sendMessage(PlayerCancellation.CANCEL_MESSAGE);
        Bukkit.getPluginManager().registerEvents(this, ZombiesPlugin.INSTANCE);
    }

    private void cleanup() {
        HandlerList.unregisterAll(this);
    }

    @EventHandler
    private void onPlayerSwitchHands(final PlayerSwapHandItemsEvent event) {
        if (!event.getPlayer().equals(player)) {
            return;
        }
        callback.accept(EntityPosition.ofEntity(event.getPlayer()));
        cleanup();
    }

    @EventHandler
    private void onPlayerCancel(final PlayerCancelCommandEvent event) {
        if (!event.getPlayer().equals(player)) {
            return;
        }
        cancelCallback.run();
        cleanup();
    }

    @EventHandler
    private void onPlayerQuit(final PlayerQuitEvent event) {
        if (!event.getPlayer().equals(player)) {
            return;
        }
        cancelCallback.run();
        cleanup();
    }
}
