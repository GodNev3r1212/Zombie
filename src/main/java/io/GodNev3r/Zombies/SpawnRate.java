package io.GodNev3r.Zombies;

import io.GodNev3r.Zombies.zombie.ZombieType;

import java.util.List;
import java.util.Map;

public record SpawnRate(int spawnDelay, Map<ZombieType, Integer> zombies, ZombieType boss) {
    public static final List<SpawnRate> SPAWN_RATES = List.of(
            // 1:
            new SpawnRate(5 * 20, Map.of(
                    ZombieType.NORMAL_EASY, 10
            )),
            // 2:
            new SpawnRate(4 * 20 + 10, Map.of(
                    ZombieType.NORMAL_EASY, 7,
                    ZombieType.NORMAL_MEDIUM, 5
            )),
            // 3:
            new SpawnRate(4 * 20, Map.of(
                    ZombieType.NORMAL_EASY, 5,
                    ZombieType.NORMAL_MEDIUM, 7,
                    ZombieType.NORMAL_HARD, 2
            )),
            // 4:
            new SpawnRate(3 * 20 + 10, Map.of(
                    ZombieType.NORMAL_EASY, 3,
                    ZombieType.NORMAL_MEDIUM, 7,
                    ZombieType.NORMAL_HARD, 6
            )),
            // 5:
            new SpawnRate(3 * 20, Map.of(
                    ZombieType.NORMAL_MEDIUM, 10,
                    ZombieType.LITTLE_BOMBIE, 8
            )),
            // 6:
            new SpawnRate(3 * 20, Map.of(
                    ZombieType.ZOMBIE_WOLF, 8,
                    ZombieType.NORMAL_HARD, 8,
                    ZombieType.PIG_ZOMBIE, 2
            )),
            // 7:
            new SpawnRate(2 * 20 + 10, Map.of(
                    ZombieType.NORMAL_HARD, 4,
                    ZombieType.EMPOWERED_ZOMBIE, 3,
                    ZombieType.PIG_ZOMBIE, 8,
                    ZombieType.GUARDIAN_ZOMBIE, 2
            )),
            // 8:
            new SpawnRate(2 * 20 + 10, Map.of(
                    ZombieType.NORMAL_HARD, 4,
                    ZombieType.EMPOWERED_ZOMBIE, 3,
                    ZombieType.ZOMBIE_WOLF, 8,
                    ZombieType.NORMAL_MEDIUM, 3
            )),
            // 9:
            new SpawnRate(2 * 20, Map.of(
                    ZombieType.NORMAL_HARD, 7,
                    ZombieType.ZOMBIE_WOLF, 13
            )),
            // 10:
            new SpawnRate(2 * 20, Map.of(
                    ZombieType.NORMAL_HARD, 10,
                    ZombieType.ZOMBIE_WOLF, 5,
                    ZombieType.PIG_ZOMBIE, 6,
                    ZombieType.LITTLE_BOMBIE, 4
            ), ZombieType.BOMBIE),
            // 11:
            new SpawnRate(2 * 20, Map.of(
                    ZombieType.NORMAL_HARD, 14,
                    ZombieType.ZOMBIE_WOLF, 4,
                    ZombieType.PIG_ZOMBIE, 5,
                    ZombieType.LITTLE_BOMBIE, 3
            )),
            // 12:
            new SpawnRate(2 * 20, Map.of(
                    ZombieType.MAGMA_ZOMBIE, 15,
                    ZombieType.EMPOWERED_ZOMBIE, 5,
                    ZombieType.NORMAL_HARD, 10
            )),
            // 13
            new SpawnRate(30, Map.of(
                    ZombieType.MAGMA_ZOMBIE, 15,
                    ZombieType.EMPOWERED_ZOMBIE, 5,
                    ZombieType.NORMAL_HARD, 10,
                    ZombieType.FIRE_ZOMBIE, 2
            )),
            // 14:
            new SpawnRate(30, Map.of(
                    ZombieType.MAGMA_ZOMBIE, 15,
                    ZombieType.NORMAL_HARD, 15,
                    ZombieType.FIRE_ZOMBIE, 3,
                    ZombieType.GUARDIAN_ZOMBIE, 3
            )),
            // 15:
            new SpawnRate(30, Map.of(
                    ZombieType.MAGMA_ZOMBIE, 15,
                    ZombieType.NORMAL_HARD, 15,
                    ZombieType.LITTLE_BOMBIE, 8
            )),
            // 16:
            new SpawnRate(25, Map.of(
                    ZombieType.GUARDIAN_ZOMBIE, 4,
                    ZombieType.FIRE_ZOMBIE, 4,
                    ZombieType.NORMAL_HARD, 15,
                    ZombieType.LITTLE_BOMBIE, 8,
                    ZombieType.ZOMBIE_WOLF, 8,
                    ZombieType.MAGMA_ZOMBIE, 4
            )),
            // 17:
            new SpawnRate(25, Map.of(
                    ZombieType.GUARDIAN_ZOMBIE, 10,
                    ZombieType.FIRE_ZOMBIE, 10,
                    ZombieType.ZOMBIE_WOLF, 10,
                    ZombieType.NORMAL_HARD, 5,
                    ZombieType.EMPOWERED_ZOMBIE, 5,
                    ZombieType.PIG_ZOMBIE, 10
            )),
            // 18
            new SpawnRate(25, Map.of(
                    ZombieType.GUARDIAN_ZOMBIE, 20,
                    ZombieType.FIRE_ZOMBIE, 15,
                    ZombieType.ZOMBIE_WOLF, 15,
                    ZombieType.NORMAL_HARD, 15,
                    ZombieType.PIG_ZOMBIE, 15,
                    ZombieType.LITTLE_BOMBIE, 5
            )),
            // 19:
            new SpawnRate(25, Map.of(
                    ZombieType.FIRE_ZOMBIE, 8,
                    ZombieType.MAGMA_ZOMBIE, 10,
                    ZombieType.PIG_ZOMBIE, 8,
                    ZombieType.NORMAL_HARD, 14,
                    ZombieType.GUARDIAN_ZOMBIE, 4
            )),
            // 20:
            new SpawnRate(25, Map.of(
                    ZombieType.FIRE_ZOMBIE, 10,
                    ZombieType.MAGMA_ZOMBIE, 10,
                    ZombieType.NORMAL_HARD, 16,
                    ZombieType.GUARDIAN_ZOMBIE, 6,
                    ZombieType.LITTLE_BOMBIE, 6
            ), ZombieType.INFERNO),
            // 21:
            new SpawnRate(22, Map.of(
                    ZombieType.SKELEFISH, 6,
                    ZombieType.ZOMBIE_WOLF, 12,
                    ZombieType.NORMAL_HARD, 28
            )),
            // 22:
            new SpawnRate(22, Map.of(
                    ZombieType.GUARDIAN_ZOMBIE, 10,
                    ZombieType.NORMAL_HARD, 28,
                    ZombieType.EMPOWERED_ZOMBIE, 14
            )),
            // 23: (55 zombie)
            new SpawnRate(20, Map.of(
                    ZombieType.ENDER_ZOMBIE, 8,
                    ZombieType.GUARDIAN_ZOMBIE, 10,
                    ZombieType.NORMAL_HARD, 37
            )),
            // 24: (68 zombie)
            new SpawnRate(20, Map.of(
                    ZombieType.SKELEFISH, 8,
                    ZombieType.ENDER_ZOMBIE, 10,
                    ZombieType.GUARDIAN_ZOMBIE, 10,
                    ZombieType.NORMAL_HARD, 40
            )),
            // 25: (69 zombie)
            new SpawnRate(20, Map.of(
                    ZombieType.GUARDIAN_ZOMBIE, 12,
                    ZombieType.EMPOWERED_ZOMBIE, 20,
                    ZombieType.NORMAL_HARD, 37
            )),
            // 26: round dei lupi (78 zombie)
            new SpawnRate(15, Map.of(
                    ZombieType.ZOMBIE_WOLF, 78
            )),
            // 27: (76 zombie)
            new SpawnRate(18, Map.of(
                    ZombieType.ENDER_ZOMBIE, 14,
                    ZombieType.GUARDIAN_ZOMBIE, 14,
                    ZombieType.NORMAL_HARD, 48
            )),
            // 28: (86 zombie)
            new SpawnRate(18, Map.of(
                    ZombieType.SKELEFISH, 10,
                    ZombieType.ENDER_ZOMBIE, 16,
                    ZombieType.GUARDIAN_ZOMBIE, 16,
                    ZombieType.NORMAL_HARD, 44
            )),
            // 29: (94 zombie)
            new SpawnRate(16, Map.of(
                    ZombieType.ZOMBIE_WOLF, 14,
                    ZombieType.GUARDIAN_ZOMBIE, 18,
                    ZombieType.EMPOWERED_ZOMBIE, 20,
                    ZombieType.NORMAL_HARD, 42
            )),
            // 30: boss finale (100 zombie)
            new SpawnRate(15, Map.of(
                    ZombieType.ENDER_ZOMBIE, 20,
                    ZombieType.GUARDIAN_ZOMBIE, 20,
                    ZombieType.NORMAL_HARD, 60
            ), ZombieType.BROODMOTHER)
    );

    public SpawnRate(final int spawnDelay, final Map<ZombieType, Integer> zombies) {
        this(spawnDelay, zombies, null);
    }

    public int getNumberOfZombies() {
        return zombies.values().stream().mapToInt(i -> i).sum();
    }
}