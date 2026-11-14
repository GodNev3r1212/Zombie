package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.menu.*;
import io.GodNev3r.Zombies.util.PositionUtil;
import io.GodNev3r.Zombies.weapon.WeaponType;
import io.papermc.paper.math.BlockPosition;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public final class WeaponShop implements CheckableConfig {
    public BlockPosition position;
    public WeaponType weaponType = WeaponType.RIFLE;
    public int purchasePrice = 500;
    public int refillPrice = 250;

    @Override
    public void check() throws InvalidConfigException {
        InvalidConfigException.mustBeSet(position, "posizione");
        InvalidConfigException.mustBeSet(weaponType, "tipo di arma");
    }

    public void openMenu(final Player player, final Runnable callback) {
        final Runnable reopen = () -> openMenu(player, callback);
        SelectionMenu.open(
                player,
                Component.text("Negozio di Armi"),
                callback,
                new SelectionEntry(
                        Component.text("Posizione: " + PositionUtil.format(position)),
                        Material.LEVER,
                        () -> BlockPositionSelection.open(
                                player,
                                Component.text("Posizione Negozio di Armi"),
                                reopen,
                                position -> {
                                    this.position = position;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Arma: ").append(weaponType.getDisplayName()),
                        weaponType.getDisplayMaterial(),
                        () -> EnumSelectionMenu.open(
                                WeaponType.class,
                                player,
                                Component.text("Arma in Vendita"),
                                reopen,
                                weaponType -> {
                                    this.weaponType = weaponType;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Prezzo di Acquisto: " + purchasePrice),
                        Material.GOLD_NUGGET,
                        () -> InputMenu.open(
                                player,
                                Component.text("Prezzo di Acquisto Arma"),
                                purchasePrice,
                                new IntegerInputType(),
                                purchasePrice -> {
                                    this.purchasePrice = purchasePrice;
                                    reopen.run();
                                },
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Prezzo di Ricarica: " + refillPrice),
                        Material.GOLD_NUGGET,
                        () -> InputMenu.open(
                                player,
                                Component.text("Prezzo di Ricarica Arma"),
                                refillPrice,
                                new IntegerInputType(),
                                refillPrice -> {
                                    this.refillPrice = refillPrice;
                                    reopen.run();
                                },
                                reopen
                        )
                )
        );
    }
}
