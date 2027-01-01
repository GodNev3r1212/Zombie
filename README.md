# 🧟 Zombie

A lightweight, customizable, and modular **Zombie survival / minigame plugin** for Minecraft Java Edition (Spigot / Paper).

Designed to provide smooth gameplay mechanics with a clean, extensible codebase and minimal impact on server performance (TPS & memory).

---

## ✨ Features

- **Customizable Gameplay:** Configure waves, spawn logic, difficulty, and rewards via clean YAML files.
- **Performance First:** Built to keep server load low with lightweight event handling and clean Java architecture.
- **Modular Structure:** Easy to read, maintain, and extend for developers who want to contribute or fork the project.
- **Multi-Version Friendly:** Built for Spigot/Paper `[inserisci versione, es. 1.8.8 - 1.21+]`.

---

## 📋 Requirements

- **Java:** `[es. Java 8 / Java 17 / Java 21]`
- **Server Software:** Spigot, Paper, or compatible forks

---

## 🚀 Installation

1. Download the latest `.jar` from the [Releases](../../releases) page (or build it from source).
2. Place the `.jar` file inside your server's `plugins/` folder.
3. Restart your server to generate the default configuration files.
4. Edit `plugins/Zombie/config.yml` to customize your setup and reload/restart.

---

## 🛠️ Building from Source

```bash
git clone [https://github.com/GodNev3r1212/Zombie.git](https://github.com/GodNev3r1212/Zombie.git)
cd Zombie
mvn clean package
