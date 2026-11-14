package io.GodNev3r.Zombies.weapon;

/** Il colpo danneggia anche gli zombie vicini (Zombie Zapper). maxTargets include lo zombie colpito. */
public record ChainData(int maxTargets, double radius) { }
