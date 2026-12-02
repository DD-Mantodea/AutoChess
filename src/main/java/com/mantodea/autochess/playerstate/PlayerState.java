package com.mantodea.autochess.playerstate;

public class PlayerState {
    public final Board board;

    public final Bench bench;

    public PlayerState(Board board, Bench bench) {
        this.board = board;

        this.bench = bench;
    }
}
