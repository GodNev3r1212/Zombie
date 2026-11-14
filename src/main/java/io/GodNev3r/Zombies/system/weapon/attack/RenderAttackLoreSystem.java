package io.GodNev3r.Zombies.system.weapon.attack;

import io.GodNev3r.Zombies.event.weapon.WeaponLoreRenderEvent;
import io.GodNev3r.Zombies.weapon.AttackData;
import io.GodNev3r.Zombies.weapon.Weapon;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.ArrayList;
import java.util.List;

public final class RenderAttackLoreSystem implements Listener {
    @EventHandler
    private void onWeaponLoreRender(final WeaponLoreRenderEvent event) {
        final Weapon weapon = event.getWeapon();
        final AttackData attackData = weapon.getData().attack;
        if (attackData == null) {
            return;
        }
        final List<WeaponLoreRenderEvent.Entry> loreEntries = new ArrayList<>();
        loreEntries.add(new WeaponLoreRenderEvent.Entry("Danno", Double.toString(attackData.damage())));
        if (attackData.fire()) {
            loreEntries.add(new WeaponLoreRenderEvent.Entry("Fuoco", "Sì"));
        }
        event.addLore(WeaponLoreRenderEvent.Part.ATTACK, loreEntries);
    }

}
