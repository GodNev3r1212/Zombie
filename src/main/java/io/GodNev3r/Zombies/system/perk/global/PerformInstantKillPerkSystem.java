package io.GodNev3r.Zombies.system.perk.global;

import io.GodNev3r.Zombies.perk.GlobalPerk;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.data.Component;
import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class PerformInstantKillPerkSystem implements Listener {
    @EventHandler
    private void onPlayerAttacksZombie(final PlayerAttackZombieEvent event) {
        final ZombiesWorld world = event.getWorld();
        final Component perksComponent = world.getComponent(ZombiesWorld.PERKS_COMPONENT);
        if (perksComponent == null) {
            return;
        }
        final int instantKillTime = perksComponent.get(GlobalPerk.INSTANT_KILL.getRemainingTimeAttribute());
        if (instantKillTime == 0) {
            return;
        }
        event.setKill(true);
    }
}
