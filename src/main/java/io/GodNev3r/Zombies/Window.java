package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.menu.*;
import io.GodNev3r.Zombies.util.BlockArea;
import io.GodNev3r.Zombies.util.EntityPosition;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public final class Window implements CheckableConfig {
    public String area = "";
    public EntityPosition spawnLocation;
    public BlockArea blocks;
    public BlockArea repairArea;

    public void open(final ZombiesWorld world) {
        blocks.fill(world.getBukkit(), Bukkit.createBlockData(Material.AIR));
    }

    public void close(final ZombiesWorld world) {
        blocks.fill(world.getBukkit(), Bukkit.createBlockData(Material.OAK_SLAB));
    }

    @Override
    public void check() throws InvalidConfigException {
        InvalidConfigException.mustBeSet(area, "area");
        InvalidConfigException.mustBeSet(spawnLocation, "punto di spawn");
        InvalidConfigException.mustBeSet(blocks, "blocchi");
        InvalidConfigException.mustBeSet(repairArea, "area di riparazione");
    }

    public void openMenu(final Player player, final Runnable callback) {
        final Runnable reopen = () -> openMenu(player, callback);

        SelectionMenu.open(
                player,
                Component.text("Finestra"),
                callback,
                new SelectionEntry(
                        Component.text("Area: " + (area.isEmpty() ? "_" : area)),
                        Material.OAK_FENCE,
                        () -> InputMenu.open(
                                player,
                                Component.text("Area Finestra"),
                                area,
                                new TextInputType(),
                                area -> {
                                    this.area = area;
                                    reopen.run();
                                },
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Punto di Spawn: " + spawnLocation),
                        Material.OAK_PRESSURE_PLATE,
                        () -> EntityPositionSelection.open(
                                player,
                                Component.text("Punto di Spawn Finestra"),
                                reopen,
                                spawnLocation -> {
                                    this.spawnLocation = spawnLocation;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Blocchi: " + blocks),
                        Material.GLASS,
                        () -> BlockAreaSelection.open(
                                player,
                                Component.text("Blocchi Finestra"),
                                reopen,
                                blocks -> {
                                    this.blocks = blocks;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Area di Riparazione: " + repairArea),
                        Material.BROWN_CARPET,
                        () -> BlockAreaSelection.open(
                                player,
                                Component.text("Area di Riparazione"),
                                reopen,
                                repairArea -> {
                                    this.repairArea = repairArea;
                                    reopen.run();
                                }
                        )
                )
        );
    }
}
