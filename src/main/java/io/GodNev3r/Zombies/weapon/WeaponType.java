package io.GodNev3r.Zombies.weapon;

import io.GodNev3r.Zombies.menu.MenuDisplayableEnum;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.Particle;

public enum WeaponType implements MenuDisplayableEnum {
    KNIFE(
            new WeaponData()
                    .setDisplayName(Component.text("Coltello"))
                    .setMaterial(Material.IRON_SWORD)
                    .setMelee(new MeleeData(5))
                    .setAttack(new AttackData(5, false, 10))
                    .setDelay(new DelayData(10))
    ),
    PISTOL(
            new WeaponData()
                    .setDisplayName(Component.text("Pistola"))
                    .setMaterial(Material.WOODEN_HOE)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(6, false, 10))
                    .setAmmo(new AmmoData(300, 10))
                    .setDelay(new DelayData(10))
                    .setReload(new ReloadData(30))
    ),
    RIFLE(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile"))
                    .setMaterial(Material.STONE_HOE)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.SMOKE))
                    .setAttack(new AttackData(6, false, 7))
                    .setAmmo(new AmmoData(288, 32))
                    .setDelay(new DelayData(4))
                    .setReload(new ReloadData(30))
    ),
    SHOTGUN(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile a Pompa"))
                    .setMaterial(Material.IRON_HOE)
                    .setShoot(new ShootData(10, 0.85))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(1.5, false, 8))
                    .setAmmo(new AmmoData(65, 5))
                    .setDelay(new DelayData((int) (1.4 * 20)))
                    .setReload(new ReloadData((int) (1.5 * 20)))
    ),
    SNIPER(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile di Precisione"))
                    .setMaterial(Material.WOODEN_SHOVEL)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(20, false, 30))
                    .setAmmo(new AmmoData(40, 4))
                    .setDelay(new DelayData(30))
                    .setReload(new ReloadData(40))
                    .includeInLuckyChest()
    ),
    FLAME_THROWER(
            new WeaponData()
                    .setDisplayName(Component.text("Lanciafiamme"))
                    .setMaterial(Material.GOLDEN_HOE)
                    .setShoot(new ShootData(1, 0.95))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(2, true, 4))
                    .setAmmo(new AmmoData(350, 50))
                    .setDelay(new DelayData(2))
                    .setReload(new ReloadData(60))
                    .includeInLuckyChest()
    ),
    GOLD_DIGGER(
            new WeaponData()
                    .setDisplayName(Component.text("Cercatore d'Oro").color(NamedTextColor.GOLD))
                    .setMaterial(Material.GOLDEN_PICKAXE)
                    .setAttack(new AttackData(6, false, 10))
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setDelay(new DelayData(10))
                    .setReload(new ReloadData(30))
                    .setAmmo(new AmmoData(70, 7))
                    .includeInLuckyChest()
    ),
    ELDER_GUN(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile Antico").color(NamedTextColor.DARK_AQUA))
                    .setMaterial(Material.DIAMOND_HOE)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.ELECTRIC_SPARK))
                    .setAttack(new AttackData(15, false, 20))
                    .setAmmo(new AmmoData(60, 4))
                    .setDelay(new DelayData(18))
                    .setReload(new ReloadData(40))
                    .setPierce(new PierceData(10, 3 * 20))
                    .includeInLuckyChest()
    ),
    ZOMBIE_SOAKER(
            new WeaponData()
                    .setDisplayName(Component.text("Pistola ad Acqua Zombie").color(NamedTextColor.AQUA))
                    .setMaterial(Material.DIAMOND_SHOVEL)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.SPLASH))
                    .setAttack(new AttackData(5, false, 5))
                    .setAmmo(new AmmoData(256, 32))
                    .setDelay(new DelayData(4))
                    .setReload(new ReloadData(30))
                    .setFireZombieDamageMultiplier(3)
                    .includeInLuckyChest()
    ),
    ZOMBIE_ZAPPER(
            new WeaponData()
                    .setDisplayName(Component.text("Fulminatore Zombie").color(NamedTextColor.YELLOW))
                    .setMaterial(Material.IRON_PICKAXE)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.ELECTRIC_SPARK))
                    .setAttack(new AttackData(12, false, 15))
                    .setAmmo(new AmmoData(100, 10))
                    .setDelay(new DelayData(10))
                    .setReload(new ReloadData(40))
                    .setChain(new ChainData(3, 3))
                    .includeInLuckyChest()
    ),
    ULTIMATE_PISTOL(
            new WeaponData()
                    .setDisplayName(Component.text("Pistola Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.WOODEN_HOE)
                    .setUltimate(true)
                    .setShoot(new ShootData(2, 1))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(6, false, 10))
                    .setAmmo(new AmmoData(450, 14))
                    .setDelay(new DelayData(8))
                    .setReload(new ReloadData(20))
    ),
    ULTIMATE_RIFLE(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.STONE_HOE)
                    .setUltimate(true)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.SMOKE))
                    .setAttack(new AttackData(8, false, 7))
                    .setAmmo(new AmmoData(315, 35))
                    .setDelay(new DelayData(4))
                    .setReload(new ReloadData(20))
    ),
    ULTIMATE_SHOTGUN(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile a Pompa Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.IRON_HOE)
                    .setUltimate(true)
                    .setShoot(new ShootData(10, 0.85))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    // danno per pellet stimato: 1.5 * (6.5 / 4.5), cioè la stessa proporzione base/Ultimate di Hypixel
                    .setAttack(new AttackData(1.5 * 6.5 / 4.5, false, 8))
                    .setAmmo(new AmmoData(80, 5))
                    .setDelay(new DelayData(20))
                    .setReload(new ReloadData(20))
    ),
    ULTIMATE_SNIPER(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile di Precisione Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.WOODEN_SHOVEL)
                    .setUltimate(true)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(30, false, 30))
                    .setAmmo(new AmmoData(60, 5))
                    .setDelay(new DelayData(30))
                    .setReload(new ReloadData(20))
    ),
    ULTIMATE_FLAME_THROWER(
            new WeaponData()
                    .setDisplayName(Component.text("Lanciafiamme Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.GOLDEN_HOE)
                    .setUltimate(true)
                    .setShoot(new ShootData(1, 0.95))
                    .setShootParticle(new ShootParticleData(Particle.FLAME))
                    .setAttack(new AttackData(2, true, 4))
                    .setAmmo(new AmmoData(500, 50))
                    .setDelay(new DelayData(2))
                    .setReload(new ReloadData(36))
    ),
    ULTIMATE_ELDER_GUN(
            new WeaponData()
                    .setDisplayName(Component.text("Fucile Antico Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.DIAMOND_HOE)
                    .setUltimate(true)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.ELECTRIC_SPARK))
                    .setAttack(new AttackData(20, false, 20))
                    .setAmmo(new AmmoData(100, 4))
                    .setDelay(new DelayData(16))
                    .setReload(new ReloadData(40))
                    .setPierce(new PierceData(10, 3 * 20))
    ),
    ULTIMATE_ZOMBIE_SOAKER(
            new WeaponData()
                    .setDisplayName(Component.text("Pistola ad Acqua Zombie Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.DIAMOND_SHOVEL)
                    .setUltimate(true)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.SPLASH))
                    .setAttack(new AttackData(8, false, 5))
                    .setAmmo(new AmmoData(320, 32))
                    .setDelay(new DelayData(4))
                    .setReload(new ReloadData(20))
                    .setFireZombieDamageMultiplier(4)
    ),
    ULTIMATE_ZOMBIE_ZAPPER(
            new WeaponData()
                    .setDisplayName(Component.text("Fulminatore Zombie Ultimate").color(NamedTextColor.LIGHT_PURPLE))
                    .setMaterial(Material.IRON_PICKAXE)
                    .setUltimate(true)
                    .setShoot(new ShootData(1, 1))
                    .setShootParticle(new ShootParticleData(Particle.ELECTRIC_SPARK))
                    .setAttack(new AttackData(18, false, 15))
                    .setAmmo(new AmmoData(120, 10))
                    .setDelay(new DelayData(10))
                    .setReload(new ReloadData(30))
                    .setChain(new ChainData(5, 3))
    ),
    GOLD_DIGGER_1(WeaponFactory.goldDigger(1, 8, 100, 10, 10, 28)),
    GOLD_DIGGER_2(WeaponFactory.goldDigger(2, 10, 130, 13, 8, 26)),
    GOLD_DIGGER_3(WeaponFactory.goldDigger(3, 12, 160, 16, 6, 24)),
    GOLD_DIGGER_4(WeaponFactory.goldDigger(4, 15, 200, 20, 6, 22)),
    GOLD_DIGGER_5(WeaponFactory.goldDigger(5, 20, 250, 25, 4, 20));

    public final WeaponData data;

    WeaponType(final WeaponData data) {
        this.data = data;
    }

    @Override
    public Component getDisplayName() {
        return data.displayName;
    }

    @Override
    public Material getDisplayMaterial() {
        return data.material;
    }
}
