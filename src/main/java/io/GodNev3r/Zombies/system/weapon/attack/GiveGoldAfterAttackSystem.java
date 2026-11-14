package io.GodNev3r.Zombies.system.weapon.attack;

import io.GodNev3r.Zombies.perk.GlobalPerk;
import io.GodNev3r.Zombies.ZombiesWorld;
import io.GodNev3r.Zombies.event.player.PlayerAttackZombieEvent;
import io.GodNev3r.Zombies.event.player.PlayerGoldChangeEvent;
import io.GodNev3r.Zombies.ZombiesPlayer;
import io.GodNev3r.Zombies.weapon.AttackData;
import io.GodNev3r.Zombies.weapon.Weapon;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class GiveGoldAfterAttackSystem implements Listener {
    @EventHandler
    private void onPlayerAttacksZombie(final PlayerAttackZombieEvent event) {
        final Weapon weapon = event.getWeapon();
        final AttackData attackData = weapon.getData().attack;
        if (attackData == null) {
            return;
        }
        final ZombiesPlayer player = event.getPlayer();
        final ZombiesWorld world = event.getWorld();
        final int goldBefore = player.getOrDefault(ZombiesPlayer.GOLD, 0);
        final int goldAdd = (world.isPerkEnabled(GlobalPerk.DOUBLE_GOLD) ? 2 : 1) * attackData.gold();
        final int goldAfter = goldBefore + goldAdd;
        player.set(ZombiesPlayer.GOLD, goldAfter);
        player.sendMessage(Component.text("Zombie Colpito: +%s Oro".formatted(goldAdd)).color(NamedTextColor.GOLD));
        Bukkit.getPluginManager().callEvent(new PlayerGoldChangeEvent(player, goldBefore, goldAfter));
    }
}
