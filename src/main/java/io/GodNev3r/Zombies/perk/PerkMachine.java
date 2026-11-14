package io.GodNev3r.Zombies.perk;

import io.GodNev3r.Zombies.CheckableConfig;
import io.GodNev3r.Zombies.InvalidConfigException;
import io.GodNev3r.Zombies.menu.*;
import io.GodNev3r.Zombies.util.PositionUtil;
import io.papermc.paper.math.BlockPosition;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public final class PerkMachine implements CheckableConfig {
    public BlockPosition position;
    public PlayerPerk perk = PlayerPerk.EXTRA_HEALTH;
    public int gold = 500;

    @Override
    public void check() throws InvalidConfigException {
        InvalidConfigException.mustBeSet(position, "posizione");
        InvalidConfigException.mustBeSet(perk, "perk");
    }

    public void openMenu(final Player player, final Runnable callback) {
        final Runnable reopen = () -> openMenu(player, callback);
        SelectionMenu.open(
                player,
                Component.text("Distributore di Perk"),
                callback,
                new SelectionEntry(
                        Component.text("Posizione: " + PositionUtil.format(position)),
                        Material.LEVER,
                        () -> BlockPositionSelection.open(
                                player,
                                Component.text("Posizione Distributore di Perk"),
                                reopen,
                                position -> {
                                    this.position = position;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Perk: ").append(perk.getDisplayName()),
                        perk.getDisplayMaterial(),
                        () -> EnumSelectionMenu.open(
                                PlayerPerk.class,
                                player,
                                Component.text("Perk"),
                                reopen,
                                perk -> {
                                    this.perk = perk;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Oro: " + gold).color(NamedTextColor.GOLD),
                        Material.GOLD_NUGGET,
                        () -> InputMenu.open(
                                player,
                                Component.text("Prezzo Distributore di Perk").color(NamedTextColor.GOLD),
                                gold,
                                new IntegerInputType(),
                                gold -> {
                                    this.gold = gold;
                                    reopen.run();
                                },
                                reopen
                        )
                )
        );
    }
}
