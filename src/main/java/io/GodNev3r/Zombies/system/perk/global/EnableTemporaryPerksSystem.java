package io.GodNev3r.Zombies.system.perk.global;

import io.GodNev3r.Zombies.perk.GlobalPerk;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.perk.PlayerPickupPerkItemEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class EnableTemporaryPerksSystem implements Listener {
    @EventHandler
    private void onPlayerPickupPerk(final PlayerPickupPerkItemEvent event) {
        final GlobalPerk perk = event.getPerk();
        if (perk.getTime() == 0) {
            return;
        }
        final ZombiesPlayer player = event.getPlayer();
        final ZombiesWorld world = player.getWorld();
        final Component perksComponent = world.getComponent(ZombiesWorld.PERKS_COMPONENT);
        if (perksComponent == null) {
            return;
        }
        perksComponent.set(perk.getRemainingTimeAttribute(), perk.getTime());
    }
}
