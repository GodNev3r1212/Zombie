package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.menu.*;
import io.GodNev3r.Zombies.util.BlockArea;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public final class Door implements CheckableConfig {
    public String area1 = "";
    public String area2 = "";
    public int gold = 750;
    public BlockArea position;
    public BlockArea templateOpen;
    public BlockArea templateClosed;

    public void setOpen(final ZombiesWorld world, final boolean open) {
        if (open && templateOpen == null) {
            position.fill(world.getBukkit(), Material.AIR.createBlockData());
            return;
        }
        (open ? templateOpen : templateClosed).clone(world.getBukkit(), position);
    }

    @Override
    public void check() throws InvalidConfigException {
        InvalidConfigException.mustBeSet(area1, "prima area");
        InvalidConfigException.mustBeSet(area2, "seconda area");
        InvalidConfigException.mustBeSet(position, "posizione");
        InvalidConfigException.mustBeSet(templateClosed, "template chiuso");

        if (area1.equals(area2)) {
            throw new InvalidConfigException("la prima area coincide con la seconda area");
        }
        if (!position.hasSameDimensions(templateClosed)) {
            throw new InvalidConfigException("il template chiuso non ha le stesse dimensioni della porta");
        }
        if (templateOpen != null && !position.hasSameDimensions(templateOpen)) {
            throw new InvalidConfigException("il template aperto non ha le stesse dimensioni della porta");
        }
    }

    public void openMenu(final Player player, final Runnable callback) {
        SelectionMenu.open(
                player,
                Component.text("Modifica Porta"),
                callback,
                new SelectionEntry(Component.text("Prima Area: " + area1), Material.ACACIA_DOOR, () -> InputMenu.open(
                        player,
                        Component.text("Prima Area"),
                        area1,
                        new TextInputType(),
                        area1 -> {
                            this.area1 = area1;
                            openMenu(player, callback);
                        },
                        () -> openMenu(player, callback)
                )),
                new SelectionEntry(Component.text("Seconda Area: " + area2), Material.SPRUCE_DOOR, () -> InputMenu.open(
                        player,
                        Component.text("Seconda Area"),
                        area2,
                        new TextInputType(),
                        area2 -> {
                            this.area2 = area2;
                            openMenu(player, callback);
                        },
                        () -> openMenu(player, callback)
                )),
                new SelectionEntry(Component.text("Oro: " + gold), Material.GOLD_NUGGET, () -> InputMenu.open(
                        player,
                        Component.text("Oro").color(NamedTextColor.GOLD),
                        gold,
                        new IntegerInputType(),
                        gold -> {
                            this.gold = gold;
                            openMenu(player, callback);
                        },
                        () -> openMenu(player, callback)
                )),
                new SelectionEntry(Component.text("Posizione: " + position), Material.CHERRY_DOOR, () -> BlockAreaSelection.open(
                        player,
                        Component.text("Posizione Porta"),
                        callback,
                        position -> {
                            this.position = position;
                            openMenu(player, callback);
                        }
                )),
                new SelectionEntry(
                        Component.text("Template Aperto: " + templateOpen),
                        Material.STRUCTURE_BLOCK,
                        () -> BlockAreaSelection.open(
                                player,
                                Component.text("Template Aperto"),
                                callback,
                                templateOpen -> {
                                    this.templateOpen = templateOpen;
                                    openMenu(player, callback);
                                }
                        ),
                        Component.text("Ripristina"),
                        () -> {
                            templateOpen = null;
                            openMenu(player, callback);
                        }
                ),
                new SelectionEntry(
                        Component.text("Template Chiuso: " + templateClosed),
                        Material.STRUCTURE_BLOCK,
                        () -> BlockAreaSelection.open(
                                player,
                                Component.text("Template Chiuso"),
                                callback,
                                templateClosed -> {
                                    this.templateClosed = templateClosed;
                                    openMenu(player, callback);
                                }

                        )
                )
        );
    }
}
