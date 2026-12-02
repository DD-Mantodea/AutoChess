package com.mantodea.autochess.chess;

import java.util.Set;
import net.minecraft.resources.ResourceLocation;

public class ChessDefinition {
    public final ResourceLocation id;

    public final String name;

    public final String description;

    public final ResourceLocation icon;

    public final int rarity;

    public final ChessStarDefinition[] starDefs;

    public final Set<ResourceLocation> traits;

    public ChessDefinition(ResourceLocation id, String name, String description, ResourceLocation icon, int rarity, int value, ChessStarDefinition[] starDefs, Set<ResourceLocation> traits, ChessModelDefinition model) {
        this.id = id;

        this.name = name;

        this.description = description;

        this.icon = icon;

        this.rarity = rarity;

        this.starDefs = starDefs;

        this.traits = traits;
    }

    public ChessStarDefinition getStarDef(int level) {
        return starDefs[level - 1];
    }

    public ChessModelDefinition getModel(int level) {
        return getStarDef(level).model;
    }

    public ChessStats getStats(int level) {
        return getStarDef(level).stats;
    }
}
