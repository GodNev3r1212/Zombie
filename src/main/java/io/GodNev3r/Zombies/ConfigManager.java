package io.GodNev3r.Zombies;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import io.GodNev3r.Zombies.util.json.BlockPositionTypeAdapter;
import io.GodNev3r.Zombies.util.json.FinePositionTypeAdapter;
import io.papermc.paper.math.BlockPosition;
import io.papermc.paper.math.FinePosition;
import org.bukkit.Bukkit;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ConfigManager {
    private static final String CONFIG_FILE_NAME = "data.json";
    private static final String BACKUP_DIRECTORY_NAME = "backups";
    private static final Duration CONFIG_AUTO_SAVE_DELAY = Duration.ofMinutes(20);
    private static final int MAX_BACKUPS = 30;
    private static final DateTimeFormatter BACKUP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    public static Gson createGson() {
        return new GsonBuilder()
                .serializeNulls()
                .setPrettyPrinting()
                .registerTypeAdapter(BlockPosition.class, new BlockPositionTypeAdapter())
                .registerTypeAdapter(FinePosition.class, new FinePositionTypeAdapter())
                .create();
    }

    private final ZombiesPlugin plugin;
    private ZombiesConfig config = new ZombiesConfig();

    public ConfigManager(final ZombiesPlugin plugin) {
        this.plugin = plugin;
        startAutoSaveConfigTask();
    }

    private Path getDataDirectoryPath() throws IOException {
        final Path dataFolderPath = plugin.getDataFolder().toPath();
        Files.createDirectories(dataFolderPath);
        return dataFolderPath;
    }

    private Path getBackupDirectory() throws IOException {
        final Path backupDirectory = getDataDirectoryPath().resolve(BACKUP_DIRECTORY_NAME);
        Files.createDirectories(backupDirectory);
        return backupDirectory;
    }

    private String getBackupFileName(final String prefix) {
        return prefix + LocalDateTime.now().format(BACKUP_FORMAT) + ".json";
    }

    public void backupConfig() throws IOException {
        final Path configFilePath = getDataDirectoryPath().resolve(CONFIG_FILE_NAME);
        if (!Files.exists(configFilePath)) {
            return;
        }
        final Path backupFilePath = getBackupDirectory().resolve(getBackupFileName(""));
        if (Files.exists(backupFilePath)) {
            return;
        }
        Files.copy(configFilePath, backupFilePath);
        pruneOldBackups();
    }

    /** Tiene solo gli ultimi {@link #MAX_BACKUPS} backup per non riempire il disco. */
    private void pruneOldBackups() {
        try (final var stream = Files.list(getBackupDirectory())) {
            final var backups = stream
                    .filter(path -> path.getFileName().toString().endsWith(".json"))
                    .filter(path -> !path.getFileName().toString().startsWith("corrotto-"))
                    .sorted()
                    .toList();
            for (int i = 0; i < backups.size() - MAX_BACKUPS; i++) {
                Files.deleteIfExists(backups.get(i));
            }
        } catch (final IOException e) {
            plugin.getSLF4JLogger().warn("impossibile pulire i vecchi backup", e);
        }
    }

    public void loadConfig() throws IOException {
        final Path configFilePath = getDataDirectoryPath().resolve(CONFIG_FILE_NAME);
        if (!Files.exists(configFilePath)) {
            config = new ZombiesConfig();
            return;
        }
        final String configText = Files.readString(configFilePath);
        try {
            final ZombiesConfig loaded = createGson().fromJson(configText, ZombiesConfig.class);
            config = loaded != null ? loaded : new ZombiesConfig();
        } catch (final JsonParseException e) {
            // Non sovrascrivere mai un file rovinato: ne teniamo una copia prima di ripartire da zero.
            config = new ZombiesConfig();
            final Path corruptedCopy = getBackupDirectory().resolve(getBackupFileName("corrotto-"));
            Files.copy(configFilePath, corruptedCopy, StandardCopyOption.REPLACE_EXISTING);
            throw new IOException("json non valido (copia salvata in backups/" + corruptedCopy.getFileName() + ")", e);
        }
        if (config.worlds == null) {
            config.worlds = new java.util.HashMap<>();
        }
    }

    public synchronized void saveConfig() throws IOException {
        if (config == null) {
            return;
        }
        final Path dataDirectory = getDataDirectoryPath();
        final Path configFilePath = dataDirectory.resolve(CONFIG_FILE_NAME);
        final Path tempFilePath = dataDirectory.resolve(CONFIG_FILE_NAME + ".tmp");
        Files.writeString(tempFilePath, createGson().toJson(config));
        try {
            Files.move(tempFilePath, configFilePath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (final AtomicMoveNotSupportedException e) {
            Files.move(tempFilePath, configFilePath, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private void startAutoSaveConfigTask() {
        final long delayTicks = CONFIG_AUTO_SAVE_DELAY.getSeconds() * 20;
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            try {
                saveConfig();
            } catch (final IOException e) {
                plugin.getSLF4JLogger().error("Impossibile salvare automaticamente la configurazione. Crea un backup manualmente per evitare la perdita di dati.", e);
            }
        }, delayTicks, delayTicks);
    }

    public ZombiesConfig getConfig() {
        return config;
    }
}
