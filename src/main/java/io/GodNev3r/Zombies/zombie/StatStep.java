package io.GodNev3r.Zombies.zombie;

/** Statistiche di uno zombie a partire da un certo round (valori del database di Dead End, difficoltà normale). */
public record StatStep(int fromRound, int health, double speed) { }
