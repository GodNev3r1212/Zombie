package io.GodNev3r.Zombies.util;

import io.GodNev3r.Zombies.ZombiesPlugin;
import io.GodNev3r.Zombies.util.pdc.UuidDataType;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Guardian;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Registro delle entità ausiliarie create dal plugin (guardian dei laser, cadaveri, display di casse e perk).
 *
 * Ogni entità viene:
 *  - marcata nel PDC con una chiave univoca del plugin,
 *  - tracciata a runtime per UUID,
 *  - resa non persistente, così non finisce mai salvata su disco (niente mob fantasma dopo un riavvio o un crash).
 *
 * Va usato solo dal thread principale.
 */
public final class GhostEntities {
    private static final String MARKER_KEY = "auxiliary_entity";
    /** Chiavi usate dalle versioni precedenti del plugin, per ripulire i mondi già sporchi. */
    private static final String LEGACY_GUARDIAN_KEY = "guardian_owner_zombie";
    private static final String LEGACY_CORPSE_KEY = "player";

    private static final Set<UUID> TRACKED = new LinkedHashSet<>();
    private static NamespacedKey markerKey;

    private GhostEntities() { }

    private static NamespacedKey markerKey() {
        if (markerKey == null) {
            markerKey = new NamespacedKey(ZombiesPlugin.INSTANCE, MARKER_KEY);
        }
        return markerKey;
    }

    /** Marca e traccia l'entità. Da chiamare subito dopo lo spawn. */
    public static <T extends Entity> T mark(final T entity) {
        entity.getPersistentDataContainer().set(markerKey(), PersistentDataType.BYTE, (byte) 1);
        entity.setPersistent(false);
        TRACKED.add(entity.getUniqueId());
        return entity;
    }

    public static boolean isMarked(final Entity entity) {
        return entity.getPersistentDataContainer().has(markerKey(), PersistentDataType.BYTE);
    }

    public static boolean isTracked(final UUID uuid) {
        return TRACKED.contains(uuid);
    }

    public static void untrack(final UUID uuid) {
        TRACKED.remove(uuid);
    }

    /** Copia degli UUID tracciati: sicura da iterare mentre si aggiunge o si rimuove. */
    public static List<UUID> trackedSnapshot() {
        return new ArrayList<>(TRACKED);
    }

    /** Toglie dal registro gli UUID di entità ormai rimosse o scaricate. */
    public static void pruneStale() {
        TRACKED.removeIf(uuid -> {
            final Entity entity = Bukkit.getEntity(uuid);
            return entity == null || !entity.isValid();
        });
    }

    /** Entità ausiliaria di una versione precedente, senza il marcatore attuale. */
    private static boolean isLegacy(final Entity entity) {
        if (entity instanceof Guardian) {
            return entity.getPersistentDataContainer().has(
                    new NamespacedKey(ZombiesPlugin.INSTANCE, LEGACY_GUARDIAN_KEY),
                    UuidDataType.INSTANCE
            );
        }
        if (entity instanceof ArmorStand) {
            return entity.getPersistentDataContainer().has(
                    new NamespacedKey(ZombiesPlugin.INSTANCE, LEGACY_CORPSE_KEY),
                    UuidDataType.INSTANCE
            );
        }
        return false;
    }

    /** Vero se l'entità è ausiliaria del plugin ma non è stata creata in questa sessione (residuo). */
    public static boolean isLeftover(final Entity entity) {
        if (TRACKED.contains(entity.getUniqueId())) {
            return false;
        }
        return isMarked(entity) || isLegacy(entity);
    }

    /** Rimuove tutte le entità ausiliarie di un mondo. @return quante ne ha rimosse */
    public static int removeAll(final World world) {
        int removed = 0;
        for (final UUID uuid : trackedSnapshot()) {
            final Entity entity = world.getEntity(uuid);
            if (entity == null) {
                continue;
            }
            entity.remove();
            TRACKED.remove(uuid);
            removed++;
        }
        // rete di sicurezza: entità marcate che il registro non conosce più (reload, chunk ricaricati)
        for (final Entity entity : world.getEntities()) {
            if (entity.isValid() && (isMarked(entity) || isLegacy(entity))) {
                entity.remove();
                TRACKED.remove(entity.getUniqueId());
                removed++;
            }
        }
        return removed;
    }

    /** Rimuove le entità ausiliarie di tutti i mondi e svuota il registro (disable del plugin). */
    public static int removeAll() {
        int removed = 0;
        for (final World world : Bukkit.getWorlds()) {
            removed += removeAll(world);
        }
        TRACKED.clear();
        return removed;
    }

    /** Rimuove i residui già caricati (avvio del plugin). Non tocca le entità create in questa sessione. */
    public static int sweepLeftovers(final World world) {
        int removed = 0;
        for (final Entity entity : world.getEntities()) {
            if (entity.isValid() && isLeftover(entity)) {
                entity.remove();
                removed++;
            }
        }
        return removed;
    }
}
