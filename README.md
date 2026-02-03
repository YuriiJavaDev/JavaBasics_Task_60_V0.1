# Hero Inventory (JavaBasics_Task_60_V0.1)

## 📖 Description
This project simulates the creation of a base inventory for an RPG (Role-Playing Game) hero. It demonstrates how to choose and declare appropriate **numeric primitive types** in Java based on the nature and range of the data being stored.

## 📋 Requirements Compliance
Task 60:
**Declare and initialize variables for hero stats and print them line by line.**

**Requirements:**
- Use `byte` for `characterLevel`.
- Use `short` for `armorRating`.
- Use `int` for `experiencePoints`.
- Use `long` for `goldCoins`.
- Use `float` for `magicResistance`.
- Use `double` for `criticalHitChance`.
- Print each value on a new line.

## 🚀 Architectural Stack
- **Memory Optimization**: Selecting the smallest sufficient data type (e.g., `byte` for level) to save resources.
- **Precision Management**: Utilizing `double` for hit chances where accuracy is paramount.

## 🏗️ Implementation Details
- **Suffix Usage**: The `long` type is initialized with an `L` suffix, and `float` with an `f` suffix to distinguish them from `int` and `double` literals.
- **Data Range**: Demonstrates understanding of Java's type hierarchy from 8-bit (`byte`) to 64-bit (`long`/`double`) values.

## 📋 Expected result
```text
Character Level: 1
Armor Rating: 150
Experience Points: 2500
Gold Coins: 1000000
Magic Resistance: 12.5
Critical Hit Chance: 0.0575
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── HeroInventory.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class HeroInventory {
    public static void main(String[] args) {

        byte characterLevel = 1;
        short armorRating = 150;
        int experiencePoints = 2500;
        long goldCoins = 1000000L;
        float magicResistance = 12.5f;
        double criticalHitChance = 0.0575;

        System.out.println("Character Level: " + characterLevel);
        System.out.println("Armor Rating: " + armorRating);
        System.out.println("Experience Points: " + experiencePoints);
        System.out.println("Gold Coins: " + goldCoins);
        System.out.println("Magic Resistance: " + magicResistance);
        System.out.println("Critical Hit Chance: " + criticalHitChance);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
