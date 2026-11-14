package io.GodNev3r.Zombies.system;

import io.GodNev3r.Zombies.WeaponShop;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.event.player.PlayerGoldChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponAmmoChangeEvent;
import io.GodNev3r.Zombies.event.weapon.WeaponClipChangeEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.weapon.*;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public final class InteractWithWeaponShopSystem implements Listener {
    @EventHandler
    private void onPlayerInteract(final PlayerInteractEvent event) {
        if (!event.getAction().isLeftClick()) {
            return;
        }
        final Block clickedBlock = event.getClickedBlock();
        if (clickedBlock == null) {
            return;
        }
        final ZombiesPlayer player = new ZombiesPlayer(event.getPlayer());
        final ZombiesWorld world = player.getWorld();
        if (!world.isGameRunning()) {
            return;
        }
        final WeaponShop weaponShop = world.getConfig().weaponShops.stream()
                .filter(shop -> shop.position.equals(clickedBlock.getLocation().toBlock()))
                .findAny().orElse(null);
        if (weaponShop == null) {
            return;
        }
        final Weapon heldWeapon = player.getHeldWeapon();
        if (heldWeapon == null || !heldWeapon.get(Weapon.TYPE).equals(weaponShop.weaponType)) {
            buyWeapon(player, weaponShop);
        } else {
            refillWeapon(player, weaponShop, heldWeapon);
        }
    }

    private void buyWeapon(final ZombiesPlayer player, final WeaponShop shop) {
        final int gold = player.getOrDefault(ZombiesPlayer.GOLD, 0);
        if (gold < shop.purchasePrice) {
            player.sendMessage(Component.text("Non puoi permetterti quest'arma").color(NamedTextColor.RED));
            return;
        }
        final int slot = player.getBukkit().getInventory().getHeldItemSlot();
        if (slot == 0 || slot > player.getLastWeaponSlot()) {
            player.sendMessage(Component.text("Passa a uno slot arma").color(NamedTextColor.RED));
            return;
        }
        player.giveWeapon(slot, shop.weaponType);
        player.set(ZombiesPlayer.GOLD, gold - shop.purchasePrice);
        Bukkit.getPluginManager().callEvent(new PlayerGoldChangeEvent(player, gold, gold - shop.purchasePrice));
        player.sendMessage(Component.text("Arma acquistata con successo").color(NamedTextColor.GREEN));
    }

    private void refillWeapon(final ZombiesPlayer player, final WeaponShop shop, final Weapon weapon) {
        final int gold = player.getOrDefault(ZombiesPlayer.GOLD, 0);
        if (gold < shop.refillPrice) {
            player.sendMessage(Component.text("Non puoi permetterti di ricaricare quest'arma").color(NamedTextColor.RED));
            return;
        }
        final io.GodNev3r.Zombies.data.Component ammComponent = weapon.getComponent(Weapon.AMMO);
        if (ammComponent == null) {
            player.sendMessage(Component.text("Quest'arma non può essere ricaricata").color(NamedTextColor.RED));
            return;
        }
        final AmmoData ammoData = weapon.getData().ammo;
        final int clip = ammComponent.getOrDefault(AmmoData.CLIP, 0);
        final int ammo = ammComponent.getOrDefault(AmmoData.AMMO, 0);
        final int maxAmmo = ammoData.ammo();
        final int maxClip = ammoData.clip();
        if (ammo == maxAmmo) {
            player.sendMessage(Component.text("Quest'arma è già ricaricata").color(NamedTextColor.RED));
            return;
        }
        ammComponent.set(AmmoData.CLIP, maxClip);
        ammComponent.set(AmmoData.AMMO, maxAmmo);
        Bukkit.getPluginManager().callEvent(new WeaponAmmoChangeEvent(weapon, ammo, maxAmmo));
        Bukkit.getPluginManager().callEvent(new WeaponClipChangeEvent(weapon, clip, maxClip));

        player.set(ZombiesPlayer.GOLD, gold - shop.refillPrice);
        Bukkit.getPluginManager().callEvent(new PlayerGoldChangeEvent(player, gold, gold - shop.refillPrice));

        player.sendMessage(Component.text("Arma ricaricata con successo").color(NamedTextColor.GREEN));
    }
}
