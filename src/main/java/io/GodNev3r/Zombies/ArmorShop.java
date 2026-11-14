package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.menu.*;
import io.GodNev3r.Zombies.util.PositionUtil;
import io.papermc.paper.math.BlockPosition;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;

import java.util.Map;
import java.util.Set;

public final class ArmorShop implements CheckableConfig {
    public BlockPosition position;
    public int price = 100;
    public Part part = Part.UPPER_BODY;
    public Quality quality = Quality.LEATHER;

    @Override
    public void check() throws InvalidConfigException {
        InvalidConfigException.mustBeSet(position, "posizione");
        InvalidConfigException.mustBeSet(part, "parte");
        InvalidConfigException.mustBeSet(quality, "qualità");
    }

    public void openMenu(final Player player, final Runnable callback) {
        final Runnable reopen = () -> openMenu(player, callback);
        SelectionMenu.open(
                player,
                Component.text("Negozio di Armature"),
                callback,
                new SelectionEntry(
                        Component.text("Posizione: " + PositionUtil.format(position)),
                        Material.LEVER,
                        () -> BlockPositionSelection.open(
                                player,
                                Component.text("Posizione Negozio di Armature"),
                                reopen,
                                position -> {
                                    this.position = position;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Prezzo: " + price),
                        Material.GOLD_NUGGET,
                        () -> InputMenu.open(
                                player,
                                Component.text("Prezzo Negozio di Armature"),
                                price,
                                new IntegerInputType(),
                                price -> {
                                    this.price = price;
                                    reopen.run();
                                },
                                reopen
                        )
                ),
                new SelectionEntry(
                        Component.text("Parte: ").append(part.getDisplayName()),
                        part.getDisplayMaterial(),
                        () -> EnumSelectionMenu.open(
                                Part.class,
                                player,
                                Component.text("Parte Armatura"),
                                reopen,
                                part -> {
                                    this.part = part;
                                    reopen.run();
                                }
                        )
                ),
                new SelectionEntry(
                        Component.text("Qualità: ").append(quality.getDisplayName()),
                        quality.getDisplayMaterial(),
                        () -> EnumSelectionMenu.open(
                                Quality.class,
                                player,
                                Component.text("Qualità Armatura"),
                                reopen,
                                quality -> {
                                    this.quality = quality;
                                    reopen.run();
                                }
                        )
                )
        );
    }

    public enum Part implements MenuDisplayableEnum {
        UPPER_BODY,
        LOWER_BODY;

        @Override
        public Component getDisplayName() {
            return Component.text(switch (this) {
                case LOWER_BODY -> "Parte Inferiore";
                case UPPER_BODY -> "Parte Superiore";
            });
        }

        @Override
        public Material getDisplayMaterial() {
            return switch (this) {
                case LOWER_BODY -> Material.CHAINMAIL_LEGGINGS;
                case UPPER_BODY -> Material.CHAINMAIL_CHESTPLATE;
            };
        }

        public Set<EquipmentSlot> getEquipmentSlots() {
            return switch (this) {
                case UPPER_BODY -> Set.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST);
                case LOWER_BODY -> Set.of(EquipmentSlot.LEGS, EquipmentSlot.FEET);
            };
        }
    }

    public enum Quality implements MenuDisplayableEnum {
        LEATHER(Map.of(
                EquipmentSlot.HEAD, Material.LEATHER_HELMET,
                EquipmentSlot.CHEST, Material.LEATHER_CHESTPLATE,
                EquipmentSlot.LEGS, Material.LEATHER_LEGGINGS,
                EquipmentSlot.FEET, Material.LEATHER_BOOTS
        )),
        GOLD(Map.of(
                EquipmentSlot.HEAD, Material.GOLDEN_HELMET,
                EquipmentSlot.CHEST, Material.GOLDEN_CHESTPLATE,
                EquipmentSlot.LEGS, Material.GOLDEN_LEGGINGS,
                EquipmentSlot.FEET, Material.GOLDEN_BOOTS
        )),
        IRON(Map.of(
                EquipmentSlot.HEAD, Material.IRON_HELMET,
                EquipmentSlot.CHEST, Material.IRON_CHESTPLATE,
                EquipmentSlot.LEGS, Material.IRON_LEGGINGS,
                EquipmentSlot.FEET, Material.IRON_BOOTS
        ));

        public final Map<EquipmentSlot, Material> materials;

        Quality(final Map<EquipmentSlot, Material> materials) {
            this.materials = materials;
        }

        @Override
        public Component getDisplayName() {
            return switch (this) {
                case LEATHER -> Component.text("Cuoio");
                case GOLD -> Component.text("Oro").color(NamedTextColor.GOLD);
                case IRON -> Component.text("Ferro");
            };
        }

        @Override
        public Material getDisplayMaterial() {
            return switch (this) {
                case LEATHER -> Material.LEATHER;
                case GOLD -> Material.GOLD_INGOT;
                case IRON -> Material.IRON_INGOT;
            };
        }
    }
}
