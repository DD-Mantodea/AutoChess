package com.mantodea.autochess.playerstate;

import com.mantodea.autochess.chess.Chess;

public class PlayerState {
    public final Board board;

    public final Bench bench;

    public PlayerState(Board board, Bench bench) {
        this.board = board;

        this.bench = bench;
    }

    public boolean containsChess(Chess chess) {
        return board.containsChess(chess) || bench.containsChess(chess);
    }

    public boolean placeChessOnBoard(Chess chess, int row, int column) {
        if (chess == null || containsChess(chess))
            return false;

        return board.placeChess(chess, row, column);
    }

    public boolean placeChessOnBench(Chess chess, int index) {
        if (chess == null || containsChess(chess))
            return false;

        return bench.placeChess(chess, index);
    }

    public boolean moveChessToBoard(Chess chess, int row, int column) {
        if (chess == null)
            return false;

        Cell cell = board.getCellByChess(chess);

        if (cell != null)
            return board.moveChess(cell.getRow(), cell.getColumn(), row, column);

        int index = bench.getChessIndex(chess);

        if (index < 0)
            return false;

        bench.removeChess(index);

        if (board.placeChess(chess, row, column))
            return true;

        bench.placeChess(chess, index);

        return false;
    }

    public boolean moveChessToBench(Chess chess, int index) {
        if (chess == null)
            return false;

        int from = bench.getChessIndex(chess);

        if (from >= 0) {
            if (!bench.isEmpty(index))
                return false;

            bench.removeChess(from);

            return bench.placeChess(chess, index);
        }

        Cell cell = board.getCellByChess(chess);

        if (cell == null)
            return false;

        board.removeChess(cell.getRow(), cell.getColumn());

        if (bench.placeChess(chess, index))
            return true;

        board.placeChess(chess, cell.getRow(), cell.getColumn());

        return false;
    }

    public boolean removeChess(Chess chess) {
        Cell cell = board.getCellByChess(chess);

        if (cell != null) {
            board.removeChess(cell.getRow(), cell.getColumn());

            return true;
        }

        int index = bench.getChessIndex(chess);

        if (index < 0)
            return false;

        bench.removeChess(index);

        return true;
    }
}
