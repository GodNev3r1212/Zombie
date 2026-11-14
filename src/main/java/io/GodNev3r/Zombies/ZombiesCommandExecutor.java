package io.GodNev3r.Zombies;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import io.GodNev3r.Zombies.event.player.PlayerCancelCommandEvent;
import io.GodNev3r.Zombies.event.player.PlayerGoldChangeEvent;
import io.GodNev3r.Zombies.perk.PerkMachine;
import io.GodNev3r.Zombies.util.PositionUtil;
import io.GodNev3r.Zombies.weapon.WeaponType;
import io.GodNev3r.Zombies.zombie.ZombieType;
import io.papermc.paper.math.BlockPosition;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Sign;
import org.bukkit.block.data.type.Switch;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.block.sign.Side;
import org.bukkit.block.sign.SignSide;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class ZombiesCommandExecutor implements TabExecutor {
    private static final String DEAD_END_TEMPLATE = "templates/dead_end.json";

    @Override
    public boolean onCommand(
            final CommandSender sender,
            final Command command,
            final String label,
            final String[] args
    ) {
        if (args.length == 0) {
            root(sender);
            return true;
        }

        final String[] remainingArgs = Arrays.copyOfRange(args, 1, args.length);
        switch (args[0]) {
            case "config" -> config(sender);
            case "saveConfig" -> saveConfig(sender);
            case "checkConfig" -> checkConfig(sender);
            case "loadTemplate" -> loadTemplate(sender, remainingArgs);
            case "start" -> start(sender);
            case "stop" -> stop(sender);
            case "giveGold" -> giveGold(sender, remainingArgs);
            case "giveWeapon" -> giveWeapon(sender, remainingArgs);
            case "spawnZombie" -> spawnZombie(sender, remainingArgs);
            case "cancel" -> cancel(sender);
            case "placeSigns" -> placeSigns(sender, remainingArgs);
            case "dumpWorldConfig" -> dumpWorldConfig(sender);
            case "status" -> status(sender);
            case "reload" -> reload(sender);
            default -> sender.sendMessage(Component.text("comando sconosciuto").color(NamedTextColor.RED));
        }

        return true;
    }

    private static final List<String> SUBCOMMANDS = List.of(
            "config", "saveConfig", "checkConfig", "loadTemplate", "start", "stop", "status", "reload",
            "giveGold", "giveWeapon", "spawnZombie", "cancel", "placeSigns", "dumpWorldConfig"
    );

    @Override
    public List<String> onTabComplete(
            final CommandSender sender,
            final Command command,
            final String label,
            final String[] args
    ) {
        if (args.length <= 1) {
            final String prefix = args.length == 0 ? "" : args[0].toLowerCase();
            return SUBCOMMANDS.stream().filter(name -> name.toLowerCase().startsWith(prefix)).toList();
        }
        if (args.length == 2) {
            final String prefix = args[1].toLowerCase();
            final List<String> options = switch (args[0]) {
                case "giveWeapon" -> Arrays.stream(WeaponType.values()).map(type -> type.name().toLowerCase()).toList();
                case "spawnZombie" -> Arrays.stream(ZombieType.values()).map(type -> type.name().toLowerCase()).toList();
                case "loadTemplate" -> List.of("conferma");
                case "placeSigns" -> List.of("ok");
                default -> List.of();
            };
            return options.stream().filter(name -> name.startsWith(prefix)).toList();
        }
        return List.of();
    }

    private void root(final CommandSender sender) {
        final Component equalSigns = Component.text("=".repeat(10)).color(NamedTextColor.YELLOW).decorate(TextDecoration.BOLD);
        final Component obfuscatedChar = Component.text("_").decorate(TextDecoration.OBFUSCATED);
        final TextComponent.Builder builder = Component.text();

        builder.append(equalSigns).append(obfuscatedChar).appendSpace();
        builder.append(Component.text("Zombies-Plugin").color(NamedTextColor.LIGHT_PURPLE));
        builder.appendSpace().append(Component.text("(Versione %s)".formatted(ZombiesPlugin.INSTANCE.getPluginMeta().getVersion()))
                                             .color(NamedTextColor.GREEN));
        builder.appendSpace().append(obfuscatedChar).append(equalSigns);

        builder.appendNewline();
        builder.append(Component.text("Creatore: "));
        builder.append(Component.text("GodNev3r").color(NamedTextColor.GOLD));


        sender.sendMessage(builder);
    }

    private void config(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (world.isGameRunning()) {
            final String warning = "Modificare la configurazione durante una partita in corso non è supportato. " +
                    "Continua solo se sai cosa stai facendo.";
            sender.sendMessage(Component.text(warning).color(NamedTextColor.RED));
        }
        WorldConfig config = world.getConfig();
        if (config == null) {
            final ZombiesConfig globalConfig = ZombiesPlugin.INSTANCE.getGlobalConfig();
            config = new WorldConfig();
            globalConfig.worlds.put(world.getBukkit().getName(), config);
        }
        config.openMenu(player, () -> {});
    }

    private void saveConfig(final CommandSender sender) {
        try {
            ZombiesPlugin.INSTANCE.getConfigManager().saveConfig();
        } catch (final IOException e) {
            sender.sendMessage(Component.text("errore: " + e.getMessage()).color(NamedTextColor.RED));
            ZombiesPlugin.INSTANCE.getSLF4JLogger().error("impossibile salvare la configurazione", e);
            return;
        }
        sender.sendMessage(Component.text("Salvato").color(NamedTextColor.GREEN));
    }

    private void checkConfig(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            return;
        }
        final WorldConfig config = ZombiesPlugin.INSTANCE.getWorldConfig(new ZombiesWorld(player.getWorld()));
        if (config == null) {
            sender.sendMessage(Component.text("Questo mondo non è configurato"));
            return;
        }
        try {
            config.check();
        } catch (final InvalidConfigException e) {
            sender.sendMessage(Component.text(e.getMessage()).color(NamedTextColor.RED));
            return;
        }
        sender.sendMessage(Component.text("Nessun problema trovato").color(NamedTextColor.GREEN));
    }

    private void loadTemplate(final CommandSender sender, final String[] args) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (world.isGameRunning()) {
            sender.sendMessage(Component.text("Non puoi caricare un template durante una partita").color(NamedTextColor.RED));
            return;
        }
        if (world.isZombiesWorld() && (args.length == 0 || !args[0].equalsIgnoreCase("conferma"))) {
            sender.sendMessage(Component.text("Questo mondo è già configurato: il template sostituirà la configurazione attuale.").color(NamedTextColor.RED)
                                       .appendNewline()
                                       .append(Component.text("> Clicca qui per confermare <").color(NamedTextColor.GREEN)
                                                       .clickEvent(ClickEvent.runCommand("/zombies loadTemplate conferma"))));
            return;
        }
        final ZombiesConfig globalConfig = ZombiesPlugin.INSTANCE.getGlobalConfig();
        final WorldConfig config;
        try (final InputStream resource = ZombiesPlugin.INSTANCE.getResource(DEAD_END_TEMPLATE)) {
            if (resource == null) {
                sender.sendMessage(Component.text("Template non disponibile. Contatta l'autore del plugin.").color(NamedTextColor.RED));
                return;
            }
            config = ConfigManager.createGson().fromJson(
                    new InputStreamReader(resource, java.nio.charset.StandardCharsets.UTF_8),
                    WorldConfig.class
            );
        } catch (final JsonParseException | IOException e) {
            sender.sendMessage(Component.text("Template non valido. Contatta l'autore del plugin.").color(NamedTextColor.RED));
            return;
        }
        if (config == null) {
            sender.sendMessage(Component.text("Template non valido. Contatta l'autore del plugin.").color(NamedTextColor.RED));
            return;
        }
        globalConfig.worlds.put(world.getBukkit().getName(), config);
        sender.sendMessage(Component.text("Template caricato. Avvia la partita: Cliccami!").color(NamedTextColor.GREEN)
                                   .clickEvent(ClickEvent.suggestCommand("/zombies start")));
    }

    private void start(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (!world.isZombiesWorld()) {
            final Component msg = Component.text("Devi prima configurare questo mondo.").color(NamedTextColor.RED)
                    .appendNewline()
                    .append(Component.text("> Configura manualmente <")
                                    .clickEvent(ClickEvent.runCommand("/zombies config"))
                                    .color(NamedTextColor.BLUE))
                    .appendNewline()
                    .append(Component.text("> Carica la configurazione di Dead End (consigliato) <")
                                    .clickEvent(ClickEvent.runCommand("/zombies loadTemplate"))
                                    .color(NamedTextColor.GREEN));
            sender.sendMessage(msg);
            return;
        }
        if (world.isGameRunning()) {
            sender.sendMessage(Component.text("La partita è già in corso").color(NamedTextColor.RED));
            return;
        }
        try {
            world.getConfig().check();
        } catch (final InvalidConfigException e) {
            player.sendMessage(Component.text("La configurazione non è valida: " + e.getMessage()).color(NamedTextColor.RED));
            return;
        }
        world.startGame();
    }

    private void stop(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (!world.isZombiesWorld() || !world.isGameRunning()) {
            sender.sendMessage(Component.text("La partita non è in corso").color(NamedTextColor.RED));
            return;
        }
        world.endGame();
    }

    private void giveWeapon(final CommandSender sender, final String[] args) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(Component.text("Uso: /zombies giveWeapon <arma>").color(NamedTextColor.RED));
            return;
        }
        final WeaponType weaponType;
        try {
            weaponType = WeaponType.valueOf(args[0].toUpperCase());
        } catch (final IllegalArgumentException e) {
            sender.sendMessage(Component.text("Arma sconosciuta: " + args[0]).color(NamedTextColor.RED));
            return;
        }
        final ZombiesPlayer zombiesPlayer = new ZombiesPlayer(player);
        zombiesPlayer.giveWeapon(player.getInventory().getHeldItemSlot(), weaponType);
    }

    private void giveGold(final CommandSender sender, final String[] args) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(Component.text("Uso: /zombies giveGold <quantità>").color(NamedTextColor.RED));
            return;
        }
        final int goldAdd;
        try {
            goldAdd = Integer.parseInt(args[0]);
        } catch (final NumberFormatException e) {
            sender.sendMessage(Component.text("Numero non valido: " + args[0]).color(NamedTextColor.RED));
            return;
        }
        final ZombiesPlayer zombiesPlayer = new ZombiesPlayer(player);
        final int goldPrevious = zombiesPlayer.getOrDefault(ZombiesPlayer.GOLD, 0);
        final int goldAfter = Math.max(0, goldPrevious + goldAdd);
        zombiesPlayer.set(ZombiesPlayer.GOLD, goldAfter);
        Bukkit.getPluginManager().callEvent(new PlayerGoldChangeEvent(zombiesPlayer, goldPrevious, goldAfter));
    }

    private void spawnZombie(final CommandSender sender, final String[] args) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (!world.isGameRunning()) {
            sender.sendMessage(Component.text("La partita non è in corso").color(NamedTextColor.RED));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(Component.text("Uso: /zombies spawnZombie <tipo>").color(NamedTextColor.RED));
            return;
        }
        final ZombieType zombieType;
        try {
            zombieType = ZombieType.valueOf(args[0].toUpperCase());
        } catch (final IllegalArgumentException e) {
            sender.sendMessage(Component.text("Tipo di zombie sconosciuto: " + args[0]).color(NamedTextColor.RED));
            return;
        }
        world.spawnZombie(player.getLocation(), zombieType);
    }

    private void reload(final CommandSender sender) {
        if (!ZombiesPlugin.INSTANCE.getGameWorlds().isEmpty()) {
            sender.sendMessage(Component.text("Non puoi ricaricare la configurazione durante una partita").color(NamedTextColor.RED));
            return;
        }
        try {
            ZombiesPlugin.INSTANCE.getConfigManager().loadConfig();
        } catch (final IOException e) {
            sender.sendMessage(Component.text("errore: " + e.getMessage()).color(NamedTextColor.RED));
            return;
        }
        sender.sendMessage(Component.text("Configurazione ricaricata").color(NamedTextColor.GREEN));
    }

    private void status(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            sender.sendMessage(Component.text("Questo comando può essere usato solo da un giocatore").color(NamedTextColor.RED));
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (!world.isZombiesWorld()) {
            sender.sendMessage(Component.text("Questo mondo non è configurato").color(NamedTextColor.RED));
            return;
        }
        if (!world.isGameRunning()) {
            sender.sendMessage(Component.text("Nessuna partita in corso").color(NamedTextColor.YELLOW));
            return;
        }
        final int round = world.getOrDefault(ZombiesWorld.ROUND, 1);
        final int remaining = world.getOrDefault(ZombiesWorld.REMAINING_ZOMBIES, 0);
        final int onField = world.getZombies().size();
        final int alive = world.getAlivePlayers().size();
        final int total = world.getPlayers().size();
        sender.sendMessage(Component.text("Round: ", NamedTextColor.YELLOW).append(Component.text(round, NamedTextColor.GREEN))
                                   .appendNewline()
                                   .append(Component.text("Zombie da generare: ", NamedTextColor.YELLOW)).append(Component.text(remaining, NamedTextColor.GREEN))
                                   .appendNewline()
                                   .append(Component.text("Zombie in campo: ", NamedTextColor.YELLOW)).append(Component.text(onField, NamedTextColor.GREEN))
                                   .appendNewline()
                                   .append(Component.text("Giocatori vivi: ", NamedTextColor.YELLOW)).append(Component.text(alive + " / " + total, NamedTextColor.GREEN)));
    }

    private void cancel(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            return;
        }
        Bukkit.getPluginManager().callEvent(new PlayerCancelCommandEvent(player));
    }

    private record SignPosition(Block block, BlockFace direction) { }

    @FunctionalInterface
    private interface SignPositionFetcher {
        Optional<SignPosition> getSignPosition(final World world, final BlockPosition position);
    }

    private Optional<SignPosition> getShopSignPosition(final World world, final BlockPosition position) {
        final Block signBlock = position.toLocation(world).getBlock();
        Block neighbour = null;
        int modX, modZ = 0;
        searchNeighbour:
        for (modX = -1; modX <= 1; modX++) {
            for (modZ = -1 ; modZ <= 1; modZ++) {
                if ((modX == 0) == (modZ == 0)) {
                    continue;
                }
                final Block neighbourCandidate = signBlock.getRelative(modX, 0, modZ);
                if (neighbourCandidate.getType().isEmpty()) {
                    continue;
                }
                neighbour = neighbourCandidate;
                break searchNeighbour;
            }
        }
        if (neighbour == null) {
            return Optional.empty();
        }
        final int finalModX = modX;
        final int finalModZ = modZ;
        final BlockFace directionToNeighbour = Arrays.stream(BlockFace.values())
                .filter(face -> face.getModX() == finalModX && face.getModZ() == finalModZ)
                .findAny().orElseThrow();
        final BlockFace signDirection = directionToNeighbour.getOppositeFace();
        return Optional.of(new SignPosition(signBlock, signDirection));
    }

    private Optional<SignPosition> getPerkSignPosition(final World world, final BlockPosition position) {
        final Block buttonBlock = position.toLocation(world).getBlock();
        if (!(buttonBlock.getBlockData() instanceof final Switch buttonData)) {
            return Optional.empty();
        }
        final BlockFace signDirection = buttonData.getFacing();
        final Block signBlock = buttonBlock.getRelative(BlockFace.UP);
        return Optional.of(new SignPosition(signBlock, signDirection));
    }

    private boolean placeSign(
            final SignPositionFetcher fetcher,
            final World world,
            final BlockPosition position,
            final List<? extends Component> lines
    ) {
        final Optional<SignPosition> signPosition = fetcher.getSignPosition(world, position);
        if (signPosition.isEmpty()) {
            return false;
        }
        final Block signBlock = signPosition.get().block();
        signBlock.setType(Material.OAK_WALL_SIGN);
        final WallSign signData = (WallSign) signBlock.getBlockData();
        signData.setFacing(signPosition.get().direction());
        signBlock.setBlockData(signData);
        final Sign signState = (Sign) signBlock.getState();
        final SignSide signFront = signState.getSide(Side.FRONT);
        signFront.setGlowingText(true);
        for (int i = 0; i < lines.size(); i++) {
            final Component line = lines.get(i);
            signFront.line(i, line);
        }
        signState.update();
        return true;
    }

    private void placeSigns(final CommandSender sender, final String[] args) {
        if (!(sender instanceof final Player player)) {
            return;
        }

        if (args.length == 0 || !args[0].equalsIgnoreCase("ok")) {
            final TextComponent.Builder builder = Component.text();
            builder.append(Component.text("Eseguendo questo comando verranno posizionati dei cartelli in ogni negozio di armature e di armi."));
            builder.appendNewline();
            builder.append(Component.text("I blocchi esistenti verranno rimossi. L'operazione non può essere annullata").color(NamedTextColor.RED));
            builder.appendNewline();
            builder.append(Component.text("> Clicca qui per confermare <")
                                   .clickEvent(ClickEvent.runCommand("/zombies placeSigns ok"))
                                   .color(NamedTextColor.BLUE));
            sender.sendMessage(builder);
            return;
        }

        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (!world.isZombiesWorld()) {
            return;
        }
        final WorldConfig config = world.getConfig();
        final List<BlockPosition> errors = new ArrayList<>();
        for (final ArmorShop armorShop : config.armorShops) {
            if (armorShop.position == null || armorShop.quality == null || armorShop.part == null) {
                continue;
            }
            final boolean ok = placeSign(this::getShopSignPosition, world.getBukkit(), armorShop.position, List.of(
                    Component.text("Armatura in ").append(armorShop.quality.getDisplayName()),
                    armorShop.part.getDisplayName(),
                    Component.text(armorShop.price + " Oro").color(NamedTextColor.GOLD)
            ));
            if (!ok) {
                errors.add(armorShop.position);
            }
        }
        for (final WeaponShop weaponShop : config.weaponShops) {
            if (weaponShop.position == null || weaponShop.weaponType == null) {
                continue;
            }
            final boolean ok = placeSign(this::getShopSignPosition, world.getBukkit(), weaponShop.position, List.of(
                    weaponShop.weaponType.getDisplayName(),
                    Component.text(weaponShop.purchasePrice + " Oro").color(NamedTextColor.GOLD),
                    Component.text("Ricarica: ").append(Component.text(weaponShop.refillPrice + " Oro").color(NamedTextColor.GOLD))
            ));
            if (!ok) {
                errors.add(weaponShop.position);
            }
        }
        for (final PerkMachine perkMachine : config.perkMachines) {
            if (perkMachine.position == null || perkMachine.perk == null) {
                continue;
            }
            final boolean ok = placeSign(this::getPerkSignPosition, world.getBukkit(), perkMachine.position, List.of(
                    perkMachine.perk.getDisplayName(),
                    Component.text(perkMachine.gold + " Oro").color(NamedTextColor.GOLD)
            ));
            if (!ok) {
                errors.add(perkMachine.position);
            }
        }
        for (final BlockPosition error : errors) {
            sender.sendMessage(Component.text("Impossibile posizionare il cartello in " + PositionUtil.format(error)).color(NamedTextColor.RED));
        }
        sender.sendMessage(Component.text("Fatto").color(NamedTextColor.GREEN));
    }

    private void dumpWorldConfig(final CommandSender sender) {
        if (!(sender instanceof final Player player)) {
            return;
        }
        final ZombiesWorld world = new ZombiesWorld(player.getWorld());
        if (!world.isZombiesWorld()) {
            return;
        }
        final WorldConfig config = world.getConfig();
        final Gson gson = ConfigManager.createGson();
        final String json = gson.toJson(config);
        sender.sendMessage(Component.text("> Copia <").clickEvent(ClickEvent.copyToClipboard(json)).color(NamedTextColor.GREEN));
    }
}
