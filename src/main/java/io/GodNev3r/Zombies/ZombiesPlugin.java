package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.zombie.Zombie;
import io.GodNev3r.Zombies.util.GhostEntities;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.PluginCommand;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

public final class ZombiesPlugin extends JavaPlugin implements Listener {
    public static ZombiesPlugin INSTANCE;

    private ConfigManager configManager;

    @Override
    public void onEnable() {
        INSTANCE = this;

        configManager = new ConfigManager(this);
        try {
            configManager.backupConfig();
        } catch (final IOException e) {
            getSLF4JLogger().error("impossibile creare il backup del file di configurazione", e);
        }
        try {
            configManager.loadConfig();
        } catch (final IOException e) {
            getSLF4JLogger().error("impossibile caricare il file di configurazione", e);
        }

        Bukkit.getPluginManager().registerEvents(this, this);
        for (final Listener system : Systems.SYSTEMS) {
            Bukkit.getPluginManager().registerEvents(system, this);
        }

        // ripulisce i residui già caricati (crash o versioni precedenti)
        for (final World world : Bukkit.getWorlds()) {
            GhostEntities.sweepLeftovers(world);
        }

        final PluginCommand zombiesCommand = getCommand("zombies");
        if (zombiesCommand == null) {
            throw new IllegalStateException("comando 'zombies' non registrato in plugin.yml");
        }
        final ZombiesCommandExecutor zombiesCommandExecutor = new ZombiesCommandExecutor();
        zombiesCommand.setExecutor(zombiesCommandExecutor);
        zombiesCommand.setTabCompleter(zombiesCommandExecutor);
    }

    @Override
    public void onDisable() {
        if (configManager == null) {
            return;
        }
        // Durante onDisable i listener non vengono più chiamati: il cleanup va fatto qui, in modo esplicito.
        for (final ZombiesWorld world : getGameWorlds()) {
            for (final Zombie zombie : world.getZombies()) {
                zombie.getEntity().remove();
            }
            world.endGame();
        }
        GhostEntities.removeAll();
        try {
            configManager.saveConfig();
        } catch (final IOException e) {
            getSLF4JLogger().error("impossibile salvare il file di configurazione", e);
        }
    }

    public WorldConfig getWorldConfig(final ZombiesWorld world) {
        return getGlobalConfig().worlds.get(world.getBukkit().getName());
    }

    public ZombiesConfig getGlobalConfig() {
        return configManager.getConfig();
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public boolean isZombiesWorld(final ZombiesWorld world) {
        return getWorldConfig(world) != null;
    }

    public List<ZombiesWorld> getWorlds() {
        return Bukkit.getWorlds().stream().map(ZombiesWorld::new).filter(ZombiesWorld::isZombiesWorld).toList();
    }

    public List<ZombiesWorld> getGameWorlds() {
        return getWorlds().stream().filter(ZombiesWorld::isGameRunning).toList();
    }

    public List<ZombiesPlayer> getAlivePlayers() {
        return getGameWorlds().stream().map(ZombiesWorld::getAlivePlayers).flatMap(Collection::stream).toList();
    }

    public List<Weapon> getWeapons() {
        return getAlivePlayers().stream().map(ZombiesPlayer::getWeapons).flatMap(Collection::stream).toList();
    }

    public List<Zombie> getZombies() {
        return getGameWorlds().stream().map(ZombiesWorld::getZombies).flatMap(Collection::stream).toList();
    }
}
