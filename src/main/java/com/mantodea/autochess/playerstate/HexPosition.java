package com.mantodea.autochess.playerstate;

public record HexPosition(int q, int r) {
    public int distanceTo(HexPosition other) {
        int dq = q - other.q;
        int dr = r - other.r;
        
        return (Math.abs(dq) + Math.abs(dr) + Math.abs(dq + dr)) / 2;
    }

    public int getColumn() {
        return q + (r - (r & 1)) / 2;
    }

    public static HexPosition fromRowColumn(int row, int column) {
        return new HexPosition(column - (row - (row & 1)) / 2, row);
    }
}
