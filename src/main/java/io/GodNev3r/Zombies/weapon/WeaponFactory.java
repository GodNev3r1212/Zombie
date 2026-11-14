package io.GodNev3r.Zombies.weapon;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

/** Costruisce le versioni Ultimate delle armi. */
public final class WeaponFactory {
    private WeaponFactory() { }

    /**
     * Versione Ultimate stimata: +40% danno, +25% munizioni, ricarica -25%.
     * Usata solo per le armi di cui non conosco le statistiche ufficiali di Hypixel.
     */
    public static WeaponData estimatedUltimate(final WeaponData base, final String name) {
        final WeaponData data = new WeaponData()
                .setDisplayName(Component.text(name).color(NamedTextColor.LIGHT_PURPLE))
                .setMaterial(base.material)
                .setUltimate(true);
        if (base.shoot != null) data.setShoot(base.shoot);
        if (base.shootParticle != null) data.setShootParticle(base.shootParticle);
        if (base.attack != null) {
            data.setAttack(new AttackData(base.attack.damage() * 1.4, base.attack.fire(), base.attack.gold()));
        }
        if (base.ammo != null) {
            data.setAmmo(new AmmoData((int) Math.round(base.ammo.ammo() * 1.25), base.ammo.clip()));
        }
        if (base.delay != null) data.setDelay(base.delay);
        if (base.reload != null) {
            data.setReload(new ReloadData(Math.max(1, (int) Math.round(base.reload.reload() * 0.75))));
        }
        if (base.melee != null) data.setMelee(base.melee);
        data.setPierce(base.pierce);
        data.setChain(base.chain);
        data.setFireZombieDamageMultiplier(base.fireZombieDamageMultiplier);
        return data;
    }

    public static WeaponData goldDigger(final int level, final double damage, final int ammo, final int clip,
                                        final int delayTicks, final int reloadTicks) {
        return new WeaponData()
                .setDisplayName(Component.text("Cercatore d'Oro Ultimate " + toRoman(level)).color(NamedTextColor.GOLD))
                .setMaterial(org.bukkit.Material.GOLDEN_PICKAXE)
                .setUltimate(true)
                .setAttack(new AttackData(damage, false, 10))
                .setShoot(new ShootData(1, 1))
                .setShootParticle(new ShootParticleData(org.bukkit.Particle.FLAME))
                .setDelay(new DelayData(delayTicks))
                .setReload(new ReloadData(reloadTicks))
                .setAmmo(new AmmoData(ammo, clip));
    }

    private static String toRoman(final int level) {
        return switch (level) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            default -> "V";
        };
    }
}
