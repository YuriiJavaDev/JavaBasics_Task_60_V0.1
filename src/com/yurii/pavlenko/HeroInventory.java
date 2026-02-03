package com.yurii.pavlenko;

/**
 * HeroInventory: Initializes and displays basic RPG character statistics.
 * Demonstrates the use of various numeric primitive types (byte, short, int, long, float, double).
 */
public class HeroInventory {
    public static void main(String[] args) {
        // Character level (byte - enough for typical level caps)
        byte characterLevel = 1;

        // Armor rating (short - suitable for values up to 32,767)
        short armorRating = 150;

        // Accumulated experience (int - standard for large integer values)
        int experiencePoints = 2500;

        // Vast treasures (long - used for exceptionally large numbers, requires 'L' suffix)
        long goldCoins = 1000000L;

        // Resistance to magic (float - single-precision decimal, requires 'f' suffix)
        float magicResistance = 12.5f;

        // Critical hit chance (double - double-precision for high-stakes calculations)
        double criticalHitChance = 0.0575;

        // Output each statistic on a new line to display hero power
        System.out.println("Character Level: " + characterLevel);
        System.out.println("Armor Rating: " + armorRating);
        System.out.println("Experience Points: " + experiencePoints);
        System.out.println("Gold Coins: " + goldCoins);
        System.out.println("Magic Resistance: " + magicResistance);
        System.out.println("Critical Hit Chance: " + criticalHitChance);
    }
}