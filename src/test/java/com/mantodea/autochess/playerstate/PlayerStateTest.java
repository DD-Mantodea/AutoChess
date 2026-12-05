package com.mantodea.autochess.playerstate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mantodea.autochess.chess.Chess;
import org.junit.jupiter.api.Test;

class PlayerStateTest {
    @Test
    void placeChessOnBoard() {
        PlayerState state = new PlayerState(new Board(), new Bench());
        Chess chess = new TestChess();

        assertTrue(state.placeChessOnBoard(chess, 0, 0));
        assertFalse(state.placeChessOnBoard(chess, 1, 0));
        assertFalse(state.placeChessOnBench(chess, 0));
        assertTrue(state.containsChess(chess));
        assertSame(chess, state.board.getCell(0, 0).getChess());
    }

    @Test
    void moveChessFromBoardToBench() {
        PlayerState state = new PlayerState(new Board(), new Bench());
        Chess chess = new TestChess();

        state.placeChessOnBoard(chess, 0, 0);

        assertTrue(state.moveChessToBench(chess, 0));
        assertFalse(state.board.containsChess(chess));
        assertEquals(0, state.bench.getChessIndex(chess));
        assertSame(chess, state.bench.getChess(0));
    }

    @Test
    void moveChessFromBenchToBoard() {
        PlayerState state = new PlayerState(new Board(), new Bench());
        Chess chess = new TestChess();

        state.placeChessOnBench(chess, 4);

        assertTrue(state.moveChessToBoard(chess, 2, 3));
        assertEquals(-1, state.bench.getChessIndex(chess));
        assertSame(chess, state.board.getCell(2, 3).getChess());
    }

    @Test
    void moveChessKeepsPositionWhenTargetOccupied() {
        PlayerState state = new PlayerState(new Board(), new Bench());
        Chess first = new TestChess();
        Chess second = new TestChess();

        state.placeChessOnBoard(first, 0, 0);
        state.placeChessOnBoard(second, 4, 4);

        assertFalse(state.moveChessToBoard(first, 4, 4));
        assertSame(first, state.board.getCell(0, 0).getChess());
        assertSame(second, state.board.getCell(4, 4).getChess());
    }

    @Test
    void moveChessFromBenchStaysOnBenchWhenBoardOccupied() {
        PlayerState state = new PlayerState(new Board(), new Bench());
        Chess first = new TestChess();
        Chess second = new TestChess();

        state.placeChessOnBench(first, 2);
        state.placeChessOnBoard(second, 3, 3);

        assertFalse(state.moveChessToBoard(first, 3, 3));
        assertEquals(2, state.bench.getChessIndex(first));
    }

    @Test
    void removeChessFromBothContainers() {
        PlayerState state = new PlayerState(new Board(), new Bench());
        Chess onBoard = new TestChess();
        Chess onBench = new TestChess();

        state.placeChessOnBoard(onBoard, 1, 1);
        state.placeChessOnBench(onBench, 8);

        assertTrue(state.removeChess(onBoard));
        assertFalse(state.containsChess(onBoard));
        assertTrue(state.removeChess(onBench));
        assertFalse(state.containsChess(onBench));
        assertFalse(state.removeChess(onBench));
    }

    private static final class TestChess extends Chess {
        TestChess() {
            super(null);
        }
    }
}
