package io.GodNev3r.Zombies.menu;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;

public interface MenuDisplayableEnum {
    Component getDisplayName();

    Material getDisplayMaterial();
}
