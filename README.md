<div align="center">

# 🧟 Zombies

**A modular, high-performance Zombies survival minigame plugin for Minecraft (Spigot / Paper).**

Built with a clean **ECS-inspired (Entity-Component-System)** architecture, custom weapons, boss mechanics, interactive machines, and an in-game configuration menu.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Minecraft](https://img.shields.io/badge/Minecraft-Spigot%20%2F%20Paper-62B47A?style=for-the-badge&logo=minecraft&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

</div>

---

## 📸 Preview

<div align="center">
  <table>
    <tr>
      <td align="center"><strong>In-Game Config Menu</strong><br><img src="img/config.png" width="400" alt="Config Menu"/></td>
      <td align="center"><strong>Perk Machines</strong><br><img src="img/perk.png" width="400" alt="Perk Machine"/></td>
    </tr>
    <tr>
      <td align="center"><strong>Team Machine</strong><br><img src="img/team_machine.png" width="400" alt="Team Machine"/></td>
      <td align="center"><strong>Inferno Mechanics</strong><br><img src="img/inferno.png" width="400" alt="Inferno"/></td>
    </tr>
    <tr>
      <td align="center" colspan="2"><strong>Laser Attack Boss Mechanic</strong><br><img src="img/laser.png" width="600" alt="Laser Attack"/></td>
    </tr>
  </table>
</div>

---

## ✨ Key Features

- **⚔️ Custom Weapon System**
  - Configurable **ammo, clip size, reload timers, firing delay, melee attacks, piercing, and chain damage**.
  - Dynamic **item lore rendering** displaying live weapon stats.
  - Custom shot particles and upgrade support via the **Ultimate Machine**.
- **🧟 Advanced Zombie AI & Bosses**
  - Zombies actively **break through windows/barriers** with sound and progress mechanics.
  - Special attack systems: **Laser Attack** (Guardian beam), **Fireball Attack**, **Explosion Attack**, **Fire Trails**, and **Descendant Spawning**.
  - Dynamic round-based scaling for health, speed, equipment, and spawn rates.
- **🎮 Classic Zombies Gameplay Loop**
  - **Doors & Power Switch** to unlock new areas and power up machines.
  - **Weapon & Armor Shops**, **Lucky Chest** (with item shuffle animation), and **Team Machine**.
  - **Player Revive System** with downed player corpses.
  - **Player Perks** (e.g., *Flame Bullets*, *Frozen Bullets*) and **Global Temporary Perks** (e.g., *Instant Kill*, *Max Ammo*) with live BossBar timers.
  - Built-in **Dead End** arena template (`dead_end.json`).
- **🛠️ In-Game Configuration UI**
  - Configure doors, windows, shops, power switches, and spawn positions directly in-game via interactive selection menus—no painful manual coordinate editing required.
- **🧩 Clean & Extensible Architecture**
  - Organized around decoupled `system`, `event`, `data` (Components & Attributes), `weapon`, `zombie`, `perk`, and `menu` packages.
  - Full custom Bukkit Event API (`GameStartEvent`, `StartRoundEvent`, `WeaponShootEvent`, `PlayerKillZombieEvent`, `ZombieSpawnEvent`, and more).

---

## 🏗️ Project Structure

```text
src/main/java/io/GodNev3r/Zombies/
├── data/        # Entity-Component storage (Component, AttributeId, Storage)
├── event/       # Custom events (game, player, perk, weapon, zombie)
├── menu/        # Interactive in-game setup & input menus
├── perk/        # Global perks, player perks & perk machines
├── system/      # Modular game systems (weapons, zombies, lucky chest, revive, UI)
├── util/        # JSON type adapters, PersistentDataContainer types, geometry helpers
├── weapon/      # Weapon data models, factory & upgrades
└── zombie/      # Zombie data models & special attack configurations
