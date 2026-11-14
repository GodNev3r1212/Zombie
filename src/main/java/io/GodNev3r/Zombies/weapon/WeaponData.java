package io.GodNev3r.Zombies.weapon;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;

public final class WeaponData {
    public Component displayName;
    public Material material;
    public AmmoData ammo;
    public DelayData delay;
    public ReloadData reload;
    public ShootData shoot;
    public ShootParticleData shootParticle;
    public MeleeData melee;
    public AttackData attack;
    public boolean inLuckyChest;
    public PierceData pierce;
    public ChainData chain;
    public double fireZombieDamageMultiplier = 1;
    public boolean ultimate;

    public WeaponData setDisplayName(final Component displayName) {
        this.displayName = displayName;
        return this;
    }

    public WeaponData setMaterial(final Material material) {
        this.material = material;
        return this;
    }

    public WeaponData setAmmo(final AmmoData ammo) {
        this.ammo = ammo;
        return this;
    }

    public WeaponData setDelay(final DelayData delay) {
        this.delay = delay;
        return this;
    }

    public WeaponData setReload(final ReloadData reload) {
        this.reload = reload;
        return this;
    }

    public WeaponData setShoot(final ShootData shoot) {
        this.shoot = shoot;
        return this;
    }

    public WeaponData setShootParticle(final ShootParticleData shootParticle) {
        this.shootParticle = shootParticle;
        return this;
    }

    public WeaponData setMelee(final MeleeData melee) {
        this.melee = melee;
        return this;
    }

    public WeaponData setAttack(final AttackData attack) {
        this.attack = attack;
        return this;
    }

    public WeaponData setPierce(final PierceData pierce) {
        this.pierce = pierce;
        return this;
    }

    public WeaponData setChain(final ChainData chain) {
        this.chain = chain;
        return this;
    }

    public WeaponData setFireZombieDamageMultiplier(final double multiplier) {
        this.fireZombieDamageMultiplier = multiplier;
        return this;
    }

    public WeaponData setUltimate(final boolean ultimate) {
        this.ultimate = ultimate;
        return this;
    }

    public WeaponData includeInLuckyChest() {
        inLuckyChest = true;
        return this;
    }
}
