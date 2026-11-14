package io.GodNev3r.Zombies.system.zombie.break_window;

import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.zombie.BreakWindowTickEvent;
import io.GodNev3r.Zombies.zombie.BreakWindowData;
import io.GodNev3r.Zombies.zombie.Zombie;
import io.papermc.paper.math.BlockPosition;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.Objects;

public final class CancelWindowBreakingOnBlockDisappearanceSystem implements Listener {
    @EventHandler(ignoreCancelled = true)
    private void onBreakWindowTick(final BreakWindowTickEvent event) {
        final Zombie zombie = event.getZombie();
        final Component breakWindowComponent = zombie.getComponent(Zombie.BREAK_WINDOW);
        Objects.requireNonNull(breakWindowComponent);
        final BlockPosition blockPos = breakWindowComponent.get(BreakWindowData.BLOCK);
        if (blockPos == null) {
            return;
        }
        final Block block = blockPos.toLocation(event.getWorld().getBukkit()).getBlock();
        if (block.getType() == Material.AIR) {
            event.setCancelled(true);
        }
    }
}
