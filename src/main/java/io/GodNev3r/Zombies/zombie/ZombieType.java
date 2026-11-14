package io.GodNev3r.Zombies.zombie;

import io.GodNev3r.Zombies.util.PlayerHeads;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public enum ZombieType {
    NORMAL_EASY(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setBreakWindow(new BreakWindowData(40))
                    .setHealth(20)
                    .setStats(new StatStep(1, 20, 0.25), new StatStep(6, 20, 0.26), new StatStep(8, 20, 0.27), new StatStep(11, 20, 0.28), new StatStep(13, 20, 0.29), new StatStep(16, 20, 0.30), new StatStep(21, 20, 0.31), new StatStep(24, 20, 0.32), new StatStep(27, 20, 0.33), new StatStep(30, 20, 0.34))
    ),
    NORMAL_MEDIUM(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .addEquipment(EquipmentSlot.CHEST, new ItemStack(Material.LEATHER_CHESTPLATE))
                    .addEquipment(EquipmentSlot.FEET, new ItemStack(Material.LEATHER_BOOTS))
                    .setBreakWindow(new BreakWindowData(30))
                    .setHealth(20)
                    .setStats(new StatStep(1, 20, 0.25), new StatStep(6, 20, 0.26), new StatStep(8, 20, 0.27), new StatStep(11, 20, 0.28), new StatStep(13, 20, 0.29), new StatStep(16, 20, 0.30), new StatStep(21, 20, 0.31), new StatStep(24, 20, 0.32), new StatStep(27, 20, 0.33), new StatStep(30, 20, 0.34))
    ),
    NORMAL_HARD(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .addEquipment(EquipmentSlot.CHEST, new ItemStack(Material.IRON_CHESTPLATE))
                    .addEquipment(EquipmentSlot.LEGS, new ItemStack(Material.IRON_LEGGINGS))
                    .addEquipment(EquipmentSlot.HAND, new ItemStack(Material.DIAMOND_AXE))
                    .setBreakWindow(new BreakWindowData(20))
                    .setHealth(20)
                    .setStats(new StatStep(1, 20, 0.25), new StatStep(6, 20, 0.26), new StatStep(8, 20, 0.27), new StatStep(11, 20, 0.28), new StatStep(13, 20, 0.29), new StatStep(16, 20, 0.30), new StatStep(21, 20, 0.31), new StatStep(24, 20, 0.32), new StatStep(27, 20, 0.33), new StatStep(30, 20, 0.34))
    ),
    PIG_ZOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIFIED_PIGLIN)
                    .setHealth(18)
                    .setStats(new StatStep(2, 18, 0.31), new StatStep(13, 20, 0.33), new StatStep(19, 22, 0.36))
                    .setBreakWindow(new BreakWindowData(20))
                    .setFireImmune(true)
    ),
    MAGMA_CUBE(
            new ZombieData()
                    .setEntity(EntityType.MAGMA_CUBE)
                    .setHealth(4)
                    .setStats(new StatStep(12, 4, 0.44))
                    .setFireImmune(true)
                    .setInitializer(entity -> ((MagmaCube) entity).setSize(2))
    ),
    MAGMA_ZOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setBreakWindow(new BreakWindowData(20))
                    .setHealth(20)
                    .setStats(new StatStep(12, 20, 0.30), new StatStep(16, 22, 0.31), new StatStep(18, 22, 0.32), new StatStep(19, 22, 0.31), new StatStep(20, 22, 0.32))
                    .setFireImmune(true)
                    .setDescendants(new DescendantsData(ZombieType.MAGMA_CUBE, 3))
                    .addEquipment(EquipmentSlot.HAND, new ItemStack(Material.GOLDEN_SWORD))
                    .addEquipment(EquipmentSlot.HEAD, PlayerHeads.MAGMA_CUBE.createItem())
                    .addEquipment(EquipmentSlot.CHEST, new ItemStack(Material.GOLDEN_CHESTPLATE))
                    .addEquipment(EquipmentSlot.LEGS, new ItemStack(Material.GOLDEN_LEGGINGS))
                    .addEquipment(EquipmentSlot.FEET, new ItemStack(Material.GOLDEN_BOOTS))
    ),
    LITTLE_BOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setBreakWindow(new BreakWindowData(20))
                    .setHealth(8)
                    .setStats(new StatStep(5, 8, 0.36), new StatStep(15, 14, 0.405), new StatStep(25, 16, 0.42))
                    .setExplosionAttack(ExplosionAttackData.explodeOnDeath(4))
                    .addEquipment(EquipmentSlot.HEAD, new ItemStack(Material.TNT))
                    .setInitializer(entity -> ((Zombie) entity).setBaby())
    ),
    FIRE_ZOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setHealth(20)
                    .setStats(new StatStep(11, 20, 0.30), new StatStep(15, 20, 0.31), new StatStep(16, 22, 0.34), new StatStep(19, 22, 0.35))
                    .setBreakWindow(new BreakWindowData(20))
                    .setFireImmune(true)
                    .setFireAttack(new FireAttackData(3*20))
                    .addEquipment(EquipmentSlot.HAND, new ItemStack(Material.BLAZE_ROD))
    ),
    ZOMBIE_WOLF(
            new ZombieData()
                    .setEntity(EntityType.WOLF)
                    .setHealth(16)
                    .setStats(new StatStep(4, 16, 0.36), new StatStep(21, 25, 0.44), new StatStep(26, 30, 0.47), new StatStep(29, 28, 0.46))
                    .setBreakWindow(new BreakWindowData(20))
                    .setInitializer(entity -> ((Wolf) entity).setAngry(true))
    ),
    GUARDIAN_ZOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setHealth(24)
                    .setStats(new StatStep(22, 24, 0.30), new StatStep(25, 26, 0.30), new StatStep(28, 28, 0.31))
                    .setBreakWindow(new BreakWindowData(2*20))
                    .addEquipment(EquipmentSlot.HEAD, new ItemStack(Material.SEA_LANTERN))
                    .setLaserAttack(new LaserAttackData(3))
    ),
    INFERNO(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setHealth(330)
                    .setStats(new StatStep(20, 330, 0.33))
                    .addEquipment(EquipmentSlot.HAND, new ItemStack(Material.BLAZE_ROD))
                    .setFireTrail(true)
                    .setBreakWindow(new BreakWindowData(20))
                    .setFireImmune(true)
                    .setFireBallAttack(new FireBallAttackData(4, 40))
                    .setFireAttack(new FireAttackData(40))
    ),
    EMPOWERED_ZOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setHealth(18)
                    .setStats(new StatStep(7, 18, 0.30), new StatStep(17, 20, 0.30))
                    .setBreakWindow(new BreakWindowData(20))
                    .addEquipment(EquipmentSlot.HAND, new ItemStack(Material.DIAMOND_SWORD))
                    .addEquipment(EquipmentSlot.HEAD, new ItemStack(Material.LEATHER_HELMET))
                    .addEquipment(EquipmentSlot.CHEST, new ItemStack(Material.LEATHER_CHESTPLATE))
                    .addEquipment(EquipmentSlot.LEGS, new ItemStack(Material.LEATHER_LEGGINGS))
                    .addEquipment(EquipmentSlot.FEET, new ItemStack(Material.LEATHER_BOOTS))
    ),
    SKELEFISH(
            new ZombieData()
                    .setEntity(EntityType.SKELETON)
                    .setHealth(24)
                    .setStats(new StatStep(21, 24, 0.30))
                    .setBreakWindow(new BreakWindowData(20))
                    .addEquipment(EquipmentSlot.HAND, new ItemStack(Material.BOW))
    ),
    ENDERMITE(
            new ZombieData()
                    .setEntity(EntityType.ENDERMITE)
                    .setHealth(10)
                    .setStats(new StatStep(23, 10, 0.25))
    ),
    ENDER_ZOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setHealth(25)
                    .setStats(new StatStep(23, 25, 0.32), new StatStep(28, 28, 0.32))
                    .setBreakWindow(new BreakWindowData(20))
                    .setDescendants(new DescendantsData(ZombieType.ENDERMITE, 1))
                    .addEquipment(EquipmentSlot.HEAD, new ItemStack(Material.CRYING_OBSIDIAN))
                    .addEquipment(EquipmentSlot.CHEST, new ItemStack(Material.LEATHER_CHESTPLATE))
                    .addEquipment(EquipmentSlot.LEGS, new ItemStack(Material.LEATHER_LEGGINGS))
                    .addEquipment(EquipmentSlot.FEET, new ItemStack(Material.LEATHER_BOOTS))
    ),
    BROODMOTHER(
            new ZombieData()
                    .setEntity(EntityType.SPIDER)
                    .setHealth(520)
                    .setStats(new StatStep(30, 520, 0.34))
                    .setBreakWindow(new BreakWindowData(20))
                    .setLaserAttack(new LaserAttackData(4))
    ),
    BOMBIE(
            new ZombieData()
                    .setEntity(EntityType.ZOMBIE)
                    .setHealth(240)
                    .setStats(new StatStep(10, 240, 0.33))
                    .setExplosionAttack(ExplosionAttackData.explodePeriodically(2*20 + 10, 4))
                    .setBreakWindow(new BreakWindowData(20))
    );

    public final ZombieData data;

    ZombieType(final ZombieData data) {
        this.data = data;
    }
}
