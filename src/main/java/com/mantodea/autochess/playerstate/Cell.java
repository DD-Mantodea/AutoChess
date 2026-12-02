package com.mantodea.autochess.playerstate;

import com.mantodea.autochess.chess.Chess;

public class Cell {
    private final int row;

    private final int column;

    private final HexPosition hexPosition;

    private final BoardSide side;

    private Chess chess;

    public Cell(int row, int column, BoardSide side, HexPosition hexPosition) {
        this.row = row;
        
        this.column = column;
        
        this.side = side;

        this.hexPosition = hexPosition;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public HexPosition getHexPosition() {
        return hexPosition;
    }

    public BoardSide getSide() {
        return side;
    }

    public Chess getChess() {
        return chess;
    }

    void setChess(Chess chess) {
        this.chess = chess;
    }

    public boolean isEmpty() {
        return chess == null;
    }
}
