package io.GodNev3r.Zombies.weapon;

import org.bukkit.Particle;

public record ShootParticleData(
    Particle particle,
    int count,
    double spacing
) {
    public ShootParticleData(final Particle particle) {
        this(particle, 15, 1);
    }
}
