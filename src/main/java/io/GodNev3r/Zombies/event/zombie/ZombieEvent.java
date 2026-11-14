package io.GodNev3r.Zombies.event.zombie;

import io.GodNev3r.Zombies.event.ZombiesEvent;
import io.GodNev3r.Zombies.zombie.Zombie;

public abstract class ZombieEvent extends ZombiesEvent {
    private final Zombie zombie;

    protected ZombieEvent(final Zombie zombie) {
        super(zombie.getWorld());
        this.zombie = zombie;
    }

    public Zombie getZombie() {
        return zombie;
    }
}
