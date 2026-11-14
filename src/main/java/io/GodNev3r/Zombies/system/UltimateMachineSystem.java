package io.GodNev3r.Zombies.system;

import io.GodNev3r.Zombies.WorldConfig;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.event.player.PlayerGoldChangeEvent;
import io.GodNev3r.Zombies.weapon.Weapon;
import io.GodNev3r.Zombies.weapon.WeaponType;
import io.GodNev3r.Zombies.weapon.WeaponUpgrades;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public final class UltimateMachineSystem implements Listener {
    @EventHandler
    private void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        final Block clicked = event.getClickedBlock();
        if (clicked == null) {
            return;
        }
        final ZombiesPlayer player = new ZombiesPlayer(event.getPlayer());
        final ZombiesWorld world = player.getWorld();
        if (!world.isGameRunning() || !player.isAlive()) {
            return;
        }
        final WorldConfig config = world.getConfig();
        if (config == null || config.ultimateMachine == null) {
            return;
        }
        if (!clicked.getLocation().toBlock().equals(config.ultimateMachine)) {
            return;
        }
        event.setCancelled(true);

        final Weapon weapon = player.getHeldWeapon();
        if (weapon == null) {
            player.sendMessage(Component.text("Tieni in mano l'arma da potenziare").color(NamedTextColor.RED));
            return;
        }
        final WeaponType next = WeaponUpgrades.next(weapon.getType());
        if (next == null) {
            player.sendMessage(Component.text("Quest'arma non può essere potenziata").color(NamedTextColor.RED));
            return;
        }
        if (!player.requireGold(WeaponUpgrades.PRICE)) {
            return;
        }
        final int slot = weapon.getSlot();
        player.pay(WeaponUpgrades.PRICE);
        player.giveWeapon(slot, next);
        player.getBukkit().playSound(player.getBukkit().getLocation(), Sound.BLOCK_ANVIL_USE, 1, 1);
        player.sendMessage(Component.text("Arma potenziata: ").color(NamedTextColor.LIGHT_PURPLE)
                                   .append(next.getDisplayName()));
    }
}
