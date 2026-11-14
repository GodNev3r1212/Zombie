package io.GodNev3r.Zombies.perk;

import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.data.AttributeId;
import io.GodNev3r.Zombies.menu.MenuDisplayableEnum;
import io.GodNev3r.Zombies.util.pdc.EnumPersistentDataType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public enum PlayerPerk implements MenuDisplayableEnum {
    FLAME_BULLETS(Material.FIRE_CHARGE, Component.text("Proiettili Infuocati").color(NamedTextColor.YELLOW)),
    FROZEN_BULLETS(Material.ICE, Component.text("Proiettili Congelanti").color(NamedTextColor.BLUE)),
    SPEED(Material.RABBIT_FOOT, Component.text("Velocità").color(NamedTextColor.YELLOW)) {
        @Override
        public void enable(final ZombiesPlayer player) {
            player.getBukkit().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, PotionEffect.INFINITE_DURATION, 1));
        }

        @Override
        public void disable(final ZombiesPlayer player) {
            player.getBukkit().removePotionEffect(PotionEffectType.SPEED);
        }
    },
    QUICK_FIRE(Material.WOODEN_HOE, Component.text("Fuoco Rapido").color(NamedTextColor.LIGHT_PURPLE)),
    EXTRA_HEALTH(Material.GOLDEN_APPLE, Component.text("Salute Extra").color(NamedTextColor.RED)) {
        @Override
        public void enable(final ZombiesPlayer player) {
            final AttributeInstance maxHealth = player.getBukkit().getAttribute(Attribute.GENERIC_MAX_HEALTH);
            maxHealth.setBaseValue(30);
            player.getBukkit().setHealth(30);
        }

        @Override
        public void disable(final ZombiesPlayer player) {
            final AttributeInstance maxHealth = player.getBukkit().getAttribute(Attribute.GENERIC_MAX_HEALTH);
            maxHealth.setBaseValue(20);
        }
    },
    EXTRA_WEAPON(Material.CHEST, Component.text("Arma Extra").color(NamedTextColor.GREEN)),
    FAST_REVIVE(Material.COOKIE, Component.text("Rianimazione Rapida").color(NamedTextColor.BLUE));

    public static final AttributeId<Boolean> IS_PLAYER_PERK = new AttributeId<>("is_player_perk", PersistentDataType.BOOLEAN);
    public static final AttributeId<PlayerPerk> TYPE = new AttributeId<>("type", new EnumPersistentDataType<>(PlayerPerk.class));

    private final Material material;
    private final Component name;

    PlayerPerk(final Material material, final Component name) {
        this.material = material;
        this.name = name;
    }

    public void enable(final ZombiesPlayer player) { }

    public void disable(final ZombiesPlayer player) { }

    @Override
    public Material getDisplayMaterial() {
        return material;
    }

    @Override
    public Component getDisplayName() {
        return name;
    }
}
