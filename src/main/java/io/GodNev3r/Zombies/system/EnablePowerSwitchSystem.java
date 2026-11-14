package io.GodNev3r.Zombies.system;

import io.GodNev3r.Zombies.WorldConfig;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.ZombiesWorld;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public final class EnablePowerSwitchSystem implements Listener {
    @EventHandler
    private void onPlayerInteract(final PlayerInteractEvent event) {
        if (!event.getAction().isRightClick()) {
            return;
        }
        final Block clickedBlock = event.getClickedBlock();
        if (clickedBlock == null) {
            return;
        }
        final ZombiesPlayer player = new ZombiesPlayer(event.getPlayer());
        final ZombiesWorld world = player.getWorld();
        if (!world.isGameRunning()) {
            return;
        }
        final WorldConfig config = world.getConfig();
        if (config.powerSwitch == null) {
            return;
        }
        if (!clickedBlock.getLocation().toBlock().equals(config.powerSwitch.position)) {
            return;
        }
        final boolean powerSwitchOn = world.getOrDefault(ZombiesWorld.POWER_SWITCH, false);
        if (powerSwitchOn) {
            player.sendMessage(Component.text("L'interruttore della corrente è già attivo").color(NamedTextColor.RED));
            return;
        }
        if (!player.requireGold(config.powerSwitch.gold)) {
            return;
        }
        player.pay(config.powerSwitch.gold);
        world.showTitle(Title.title(Component.text(player.getBukkit().getName() + " ha attivato l'interruttore della corrente"), Component.empty()));
        world.set(ZombiesWorld.POWER_SWITCH, true);
    }
}
