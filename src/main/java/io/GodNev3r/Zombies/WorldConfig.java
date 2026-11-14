package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.menu.*;
import io.GodNev3r.Zombies.perk.PerkMachine;
import io.GodNev3r.Zombies.util.PositionUtil;
import io.papermc.paper.math.BlockPosition;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class WorldConfig implements CheckableConfig {
    public String startArea = "";
    public final List<Door> doors = new ArrayList<>();
    public final List<Window> windows = new ArrayList<>();
    public final List<WeaponShop> weaponShops = new ArrayList<>();
    public final List<ArmorShop> armorShops = new ArrayList<>();
    public final List<LuckyChest> luckyChests = new ArrayList<>();
    public final List<PerkMachine> perkMachines = new ArrayList<>();
    public PowerSwitch powerSwitch;
    public BlockPosition teamMachine;
    public BlockPosition ultimateMachine;
    public boolean autoStartStop;
    public boolean preventBuilding;

    @Override
    public void check() throws InvalidConfigException {
        InvalidConfigException.mustBeSet(startArea, "area di partenza");
        InvalidConfigException.checkList(doors, true, "porte");
        InvalidConfigException.checkList(windows, false, "finestre");
        InvalidConfigException.checkList(weaponShops, true, "negozi di armi");
        InvalidConfigException.checkList(armorShops, true, "negozi di armature");
        InvalidConfigException.checkList(luckyChests, true, "casse fortunate");
        InvalidConfigException.checkList(perkMachines, true, "distributori di perk");
        if (powerSwitch != null) {
            powerSwitch.check();
        }
    }

    public void openMenu(final Player player, final Runnable callback) {
        final Runnable reopen = () -> openMenu(player, callback);

        SelectionMenu.open(
                player,
                Component.text("Configurazione Zombies").color(NamedTextColor.YELLOW).decorate(TextDecoration.BOLD),
                callback,
                new SelectionEntry(
                        Component.text("Area di Partenza: " + (startArea.isEmpty() ? "_" : startArea)),
                        Material.OAK_FENCE,
                        () -> InputMenu.open(
                                player,
                                Component.text("Area di Partenza"),
                                startArea,
                                new TextInputType(),
                                startArea -> {
                                    this.startArea = startArea;
                                    reopen.run();
                                },
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Porte"),
                        Material.ACACIA_DOOR,
                        () -> ListConfigMenu.open(
                                player,
                                Component.text("Porte"),
                                doors,
                                Material.ACACIA_DOOR,
                                door -> Component.text("Porta da %s a %s".formatted(door.area1.isEmpty() ? "_" : door.area1, door.area2.isEmpty() ? "_" : door.area2)),
                                Door::new,
                                door -> door.openMenu(player, reopen),
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Finestre"),
                        Material.GLASS,
                        () -> ListConfigMenu.open(
                                player,
                                Component.text("Finestre"),
                                windows,
                                Material.ACACIA_DOOR,
                                window -> Component.text("Finestra in: " + (window.area.isEmpty() ? "_" : window.area)),
                                Window::new,
                                window -> window.openMenu(player, reopen),
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Negozi di Armi"),
                        Material.WOODEN_HOE,
                        () -> ListConfigMenu.open(
                                player,
                                Component.text("Negozi di Armi"),
                                weaponShops,
                                Material.WOODEN_HOE,
                                shop -> Component.text("Negozio di Armi: ").append(shop.weaponType.getDisplayName()),
                                WeaponShop::new,
                                shop -> shop.openMenu(player, reopen),
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Negozi di Armature"),
                        Material.IRON_CHESTPLATE,
                        () -> ListConfigMenu.open(
                                player,
                                Component.text("Negozi di Armature"),
                                armorShops,
                                Material.IRON_CHESTPLATE,
                                shop -> Component.text("Negozio di Armature: ").append(shop.quality.getDisplayName())
                                        .appendSpace().append(shop.part.getDisplayName()),
                                ArmorShop::new,
                                shop -> shop.openMenu(player, reopen),
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Casse Fortunate"),
                        Material.CHEST,
                        () -> ListConfigMenu.open(
                                player,
                                Component.text("Casse Fortunate"),
                                luckyChests,
                                Material.CHEST,
                                luckyChest -> Component.text("Cassa Fortunata a " + PositionUtil.format(luckyChest.position)),
                                LuckyChest::new,
                                luckChest -> luckChest.openMenu(player, reopen),
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Distributori di Perk"),
                        Material.COMMAND_BLOCK,
                        () -> ListConfigMenu.open(
                                player,
                                Component.text("Distributori di Perk"),
                                perkMachines,
                                Material.COMMAND_BLOCK,
                                machine -> Component.text("Distributore di Perk: ").append(machine.perk.getDisplayName()),
                                PerkMachine::new,
                                machine -> machine.openMenu(player, reopen),
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Interruttore della Corrente" + (powerSwitch == null ? ": null" : "")),
                        Material.LEVER,
                        () -> (powerSwitch != null ? powerSwitch : (powerSwitch = new PowerSwitch())).openMenu(player, reopen),
                        Component.text("Rimuovi").color(NamedTextColor.RED),
                        () -> {
                            powerSwitch = null;
                            reopen.run();
                        }
                ),
                new SelectionEntry(
                        Component.text("Macchina di Squadra: " + PositionUtil.format(teamMachine)),
                        Material.IRON_BLOCK,
                        () -> BlockPositionSelection.open(
                                player,
                                Component.text("Posizione Macchina di Squadra"),
                                reopen,
                                teamMachine -> {
                                    this.teamMachine = teamMachine;
                                    reopen.run();
                                }
                        ),
                        Component.text("Rimuovi").color(NamedTextColor.RED),
                        () -> {
                            teamMachine = null;
                            reopen.run();
                        }
                ),
                new SelectionEntry(
                        Component.text("Macchina Ultimate: " + PositionUtil.format(ultimateMachine)),
                        Material.ENCHANTING_TABLE,
                        () -> BlockPositionSelection.open(
                                player,
                                Component.text("Posizione Macchina Ultimate"),
                                reopen,
                                ultimateMachine -> {
                                    this.ultimateMachine = ultimateMachine;
                                    reopen.run();
                                }
                        ),
                        Component.text("Rimuovi").color(NamedTextColor.RED),
                        () -> {
                            ultimateMachine = null;
                            reopen.run();
                        }
                ),
                new SelectionEntry(
                        Component.text("Avvio / Arresto Automatico: " + autoStartStop),
                        Material.CLOCK,
                        () -> {
                            autoStartStop = !autoStartStop;
                            reopen.run();
                        }
                ),
                new SelectionEntry(
                        Component.text("Impedisci Costruzione agli Operatori: " + preventBuilding),
                        Material.BARRIER,
                        () -> {
                            preventBuilding = !preventBuilding;
                            reopen.run();
                        }
                )
        );
    }
}
