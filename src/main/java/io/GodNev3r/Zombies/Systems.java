package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.system.*;
import io.GodNev3r.Zombies.system.lucky_chest.InteractWithLuckyChestSystem;
import io.GodNev3r.Zombies.system.lucky_chest.RemoveLuckyChestItemsSystem;
import io.GodNev3r.Zombies.system.lucky_chest.ShuffleLuckyChestItemSystem;
import io.GodNev3r.Zombies.system.perk.global.*;
import io.GodNev3r.Zombies.system.perk.player.BuyPerkSystem;
import io.GodNev3r.Zombies.system.perk.player.RemovePerksOnDeathSystem;
import io.GodNev3r.Zombies.system.perk.player.RunFlameBulletsPerkSystem;
import io.GodNev3r.Zombies.system.perk.player.RunFrozenBulletsPerkSystem;
import io.GodNev3r.Zombies.system.player.*;
import io.GodNev3r.Zombies.system.player.revive.SpawnPlayerCorpseSystem;
import io.GodNev3r.Zombies.system.player.revive.TickPlayerCorpseSystem;
import io.GodNev3r.Zombies.system.weapon.RenderWeaponLoreSystem;
import io.GodNev3r.Zombies.system.weapon.ammo.*;
import io.GodNev3r.Zombies.system.weapon.attack.ApplyAttackDamageSystem;
import io.GodNev3r.Zombies.system.weapon.attack.ChainDamageSystem;
import io.GodNev3r.Zombies.system.weapon.attack.GiveGoldAfterAttackSystem;
import io.GodNev3r.Zombies.system.weapon.attack.RenderAttackLoreSystem;
import io.GodNev3r.Zombies.system.weapon.delay.*;
import io.GodNev3r.Zombies.system.weapon.melee.AttackMeleeSystem;
import io.GodNev3r.Zombies.system.weapon.melee.RenderMeleeLoreSystem;
import io.GodNev3r.Zombies.system.weapon.reload.*;
import io.GodNev3r.Zombies.system.weapon.shoot.FireBulletsSystem;
import io.GodNev3r.Zombies.system.weapon.shoot.RenderShootLoreSystem;
import io.GodNev3r.Zombies.system.weapon.shoot.SpawnParticlesAfterShotSystem;
import io.GodNev3r.Zombies.system.zombie.*;
import io.GodNev3r.Zombies.system.zombie.break_window.*;
import io.GodNev3r.Zombies.system.zombie.explosion_attack.ExplodeOnDeathSystem;
import io.GodNev3r.Zombies.system.zombie.explosion_attack.ExplodePeriodicallySystem;
import io.GodNev3r.Zombies.system.zombie.fireball_attack.DamagePlayerWhenFireballExplodesSystem;
import io.GodNev3r.Zombies.system.zombie.fireball_attack.SpawnFireballsSystem;
import io.GodNev3r.Zombies.system.zombie.laser_attack.InitLaserAttackSystem;
import io.GodNev3r.Zombies.system.zombie.laser_attack.LaserAttackDamageSystem;
import io.GodNev3r.Zombies.system.zombie.laser_attack.MoveLaserAttackGuardianSystem;
import io.GodNev3r.Zombies.system.zombie.laser_attack.RemoveLaserAttackGuardianSystem;
import org.bukkit.event.Listener;

public final class Systems {
    public static Listener[] SYSTEMS = new Listener[] {
            new BuyArmorAtShopSystem(),
            new CleanupAfterGameSystem(),
            new EnablePowerSwitchSystem(),
            new EndGameWhenPlayersDeadSystem(),
            new HandleNewPlayersSystem(),
            new InteractWithWeaponShopSystem(),
            new OpenDoorSystem(),
            new PrepareWorldAtGameStartSystem(),
            new PreventEventsSystem(),
            new RemoveLeftoverGhostEntitiesSystem(),
            new RepairWindowSystem(),
            new StartGameTimerSystem(),
            new StartNextRoundSystem(),
            new TeamMachineSystem(),
            new UltimateMachineSystem(),

            // Lucky Chest
            new InteractWithLuckyChestSystem(),
            new RemoveLuckyChestItemsSystem(),
            new ShuffleLuckyChestItemSystem(),

            // Perk

            // Global
            new EnableTemporaryPerksSystem(),
            new PerformInstantKillPerkSystem(),
            new PerformMaxAmmoPerkSystem(),
            new PickupPerkItemsSystem(),
            new RenderTemporaryPerkBossBarsSystem(),
            new SpawnPerkItemsOnZombieDeathSystem(),
            new RemovePerkItemsSystem(),
            new TickTemporaryPerksSystem(),

            // Player Perks
            new BuyPerkSystem(),
            new RemovePerksOnDeathSystem(),
            new RunFlameBulletsPerkSystem(),
            new RunFrozenBulletsPerkSystem(),

            // Player
            new DetectPlayerKillsZombieSystem(),
            new IncrementPlayerKillsSystem(),
            new MakeDeadPlayersSpectatorsSystem(),
            new RenderScoreboardSystem(),
            new RespawnDeadPlayersAfterRoundSystem(),

            // Revive
            new SpawnPlayerCorpseSystem(),
            new TickPlayerCorpseSystem(),

            // Weapon
            new RenderWeaponLoreSystem(),

            // Ammo
            new DecrementAmmoAfterWeaponUseSystem(),
            new InitAmmoSystem(),
            new PreventWeaponUseWithEmptyClipSystem(),
            new ReloadAmmoSystem(),
            new RenderAmmoClipSystem(),
            new RenderAmmoLoreSystem(),
            new RenderTotalAmmoSystem(),

            // Attack
            new ApplyAttackDamageSystem(),
            new ChainDamageSystem(),
            new GiveGoldAfterAttackSystem(),
            new RenderAttackLoreSystem(),

            // Delay
            new InitDelaySystem(),
            new PreventWeaponUseDuringDelaySystem(),
            new RenderDelayLoreSystem(),
            new RenderDelaySystem(),
            new StartDelayAfterWeaponUseSystem(),
            new TickDelaySystem(),

            // Melee
            new AttackMeleeSystem(),
            new RenderMeleeLoreSystem(),

            // Reload
            new InitReloadSystem(),
            new PreventWeaponUseDuringReloadSystem(),
            new RenderReloadLoreSystem(),
            new RenderReloadSystem(),
            new StartReloadAutoSystem(),
            new StartReloadManualSystem(),
            new TickReloadSystem(),

            // Shoot
            new FireBulletsSystem(),
            new RenderShootLoreSystem(),
            new SpawnParticlesAfterShotSystem(),

            // Zombie
            new AngerZombiesSystem(),
            new DamageZombieAfterAttackSystem(),
            new InitZombieEquipmentSystem(),
            new InitZombieHealthSystem(),
            new InitZombieSpeedSystem(),
            new MakeZombiesGlowSystem(),
            new PerformFireAttackSystem(),
            new PreventFireWhenImmuneSystem(),
            new SpawnBossSystem(),
            new SpawnDescendantsSystem(),
            new SpawnFireTrailSystem(),
            new SpawnZombiesSystem(),

            // Break Window
            new CancelMovementDuringWindowBreakingSystem(),
            new CancelWindowBreakingOnBlockDisappearanceSystem(),
            new InitWindowBreakingSystem(),
            new PlaySoundDuringWindowBreakingSystem(),
            new StartWindowBreakingSystem(),
            new TickWindowBreakingSystem(),

            // Explosion Attack
            new ExplodeOnDeathSystem(),
            new ExplodePeriodicallySystem(),

            // Fireball Attack
            new DamagePlayerWhenFireballExplodesSystem(),
            new SpawnFireballsSystem(),

            // Laser Attack
            new InitLaserAttackSystem(),
            new LaserAttackDamageSystem(),
            new MoveLaserAttackGuardianSystem(),
            new RemoveLaserAttackGuardianSystem(),
    };

    private Systems() { }
}
