package io.GodNev3r.Zombies.system;

import io.GodNev3r.Zombies.util.GhostEntities;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.EntitiesLoadEvent;

/** Elimina guardian, cadaveri e display rimasti salvati da sessioni o versioni precedenti. */
public final class RemoveLeftoverGhostEntitiesSystem implements Listener {
    @EventHandler
    private void onEntitiesLoad(final EntitiesLoadEvent event) {
        for (final Entity entity : event.getEntities()) {
            if (GhostEntities.isLeftover(entity)) {
                entity.remove();
            }
        }
    }
}
