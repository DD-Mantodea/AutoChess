package com.mantodea.autochess.chess;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Chess {
    public final UUID id;

    public final ChessDefinition definition;

    public int health;

    public int mana;

    public Chess(ChessDefinition definition) {
        this.id = UUID.randomUUID();

        this.definition = definition;
    }

    public List<Chess> getTargets() {
        return new ArrayList<>();
    }

    public void attack(Chess target) {
        
    }

    @Override 
    public boolean equals(Object other) {
        if (other instanceof Chess chess)
            return id.equals(chess.id);

        return false;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    public static boolean isSame(Chess chess, Chess other) {
        return chess != null && chess.equals(other);
    }
}
