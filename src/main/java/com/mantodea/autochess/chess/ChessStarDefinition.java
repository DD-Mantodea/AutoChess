package com.mantodea.autochess.chess;

public class ChessStarDefinition {
    public final ChessStats stats;

    public final ChessModelDefinition model;

    public ChessStarDefinition(ChessStats stats, ChessModelDefinition model) {
        this.stats = stats;

        this.model = model;
    }
}
