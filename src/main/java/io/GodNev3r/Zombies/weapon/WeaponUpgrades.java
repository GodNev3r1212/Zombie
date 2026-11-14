package io.GodNev3r.Zombies.weapon;

import java.util.EnumMap;
import java.util.Map;

public final class WeaponUpgrades {
    public static final int PRICE = 1500;

    private static final Map<WeaponType, WeaponType> UPGRADES = new EnumMap<>(WeaponType.class);

    static {
        UPGRADES.put(WeaponType.PISTOL, WeaponType.ULTIMATE_PISTOL);
        UPGRADES.put(WeaponType.RIFLE, WeaponType.ULTIMATE_RIFLE);
        UPGRADES.put(WeaponType.SHOTGUN, WeaponType.ULTIMATE_SHOTGUN);
        UPGRADES.put(WeaponType.SNIPER, WeaponType.ULTIMATE_SNIPER);
        UPGRADES.put(WeaponType.FLAME_THROWER, WeaponType.ULTIMATE_FLAME_THROWER);
        UPGRADES.put(WeaponType.ELDER_GUN, WeaponType.ULTIMATE_ELDER_GUN);
        UPGRADES.put(WeaponType.ZOMBIE_SOAKER, WeaponType.ULTIMATE_ZOMBIE_SOAKER);
        UPGRADES.put(WeaponType.ZOMBIE_ZAPPER, WeaponType.ULTIMATE_ZOMBIE_ZAPPER);
        // il Cercatore d'Oro si potenzia 5 volte
        UPGRADES.put(WeaponType.GOLD_DIGGER, WeaponType.GOLD_DIGGER_1);
        UPGRADES.put(WeaponType.GOLD_DIGGER_1, WeaponType.GOLD_DIGGER_2);
        UPGRADES.put(WeaponType.GOLD_DIGGER_2, WeaponType.GOLD_DIGGER_3);
        UPGRADES.put(WeaponType.GOLD_DIGGER_3, WeaponType.GOLD_DIGGER_4);
        UPGRADES.put(WeaponType.GOLD_DIGGER_4, WeaponType.GOLD_DIGGER_5);
    }

    private WeaponUpgrades() { }

    /** @return la versione successiva dell'arma, o null se non si può potenziare */
    public static WeaponType next(final WeaponType type) {
        return UPGRADES.get(type);
    }
}
