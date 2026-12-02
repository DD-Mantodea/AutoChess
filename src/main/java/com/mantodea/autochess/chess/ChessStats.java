package com.mantodea.autochess.chess;

public class ChessStats {
    public final int attackDamage;

    public final int abilityPower;

    public final double attackSpeed;

    public final int critChance;

    public final int critDamage;

    public final int maxHealth;

    public final int armor;

    public final int magicResist;

    public final int attackRange;

    public final int maxMana;

    public final int startingMana;

    public final int manaRegen;

    public final int manaPerAttack;

    public final int manaPerDamage;

    public final int damageAmp;

    public final int durability;

    public final int omnivamp;

    public final int buyPrice;

    public final int sellPrice;

    public ChessStats(
        int attackDamage,
        int abilityPower,
        double attackSpeed,
        int critChance,
        int critDamage,
        int maxHealth,
        int armor,
        int magicResist,
        int attackRange,
        int maxMana,
        int startingMana,
        int manaRegen,
        int manaPerAttack,
        int manaPerDamage,
        int damageAmp,
        int durability,
        int omnivamp,
        int buyPrice,
        int sellPrice
    ) {
        this.attackDamage = attackDamage;
        this.abilityPower = abilityPower;
        this.attackSpeed = attackSpeed;
        this.critChance = critChance;
        this.critDamage = critDamage;
        this.maxHealth = maxHealth;
        this.armor = armor;
        this.magicResist = magicResist;
        this.attackRange = attackRange;
        this.maxMana = maxMana;
        this.startingMana = startingMana;
        this.manaRegen = manaRegen;
        this.manaPerAttack = manaPerAttack;
        this.manaPerDamage = manaPerDamage;
        this.damageAmp = damageAmp;
        this.durability = durability;
        this.omnivamp = omnivamp;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }
}
