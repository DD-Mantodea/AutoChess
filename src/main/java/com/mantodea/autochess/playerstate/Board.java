package com.mantodea.autochess.playerstate;

import java.util.ArrayList;
import com.mantodea.autochess.chess.Chess;

public class Board {
    public static final int WIDTH = 7;

    public static final int HEIGHT = 6;

    public static final int CELL_COUNT = WIDTH * HEIGHT;

    private final Cell[][] cells = new Cell[HEIGHT][WIDTH];

    public Board() {
        for (int y = 0; y < HEIGHT; y++) {
            BoardSide side = y < HEIGHT / 2
                ? BoardSide.SELF
                : BoardSide.ENEMY;

            for (int x = 0; x < WIDTH; x++) {
                cells[y][x] = new Cell(y, x, side, HexPosition.fromRowColumn(y, x));
            }
        }
    }

    public Cell getCell(int row, int column) {
        if (!isValidCell(row, column)) {
            throw new IndexOutOfBoundsException(
                "Invalid cell position: (" + row  + ", " + column + ")"
            );
        }

        return cells[row][column];
    }

    public boolean isValidCell(int row, int column) {
        return row >= 0 && row < HEIGHT
            && column >= 0 && column < WIDTH;
    }

    public boolean placeChess(Chess chess, int row, int column) {
        Cell cell = getCell(row, column);

        if (chess == null || containsChess(chess) || !cell.isEmpty())
            return false;

        cell.setChess(chess);

        return true;
    }

    public Chess removeChess(int row, int column) {
        Cell cell = getCell(row, column);

        Chess chess = cell.getChess();

        cell.setChess(null);

        return chess;
    }

    public boolean moveChess(int fromRow, int fromColumn, int toRow, int toColumn) {
        Cell fromCell = getCell(fromRow, fromColumn);
        
        Cell toCell = getCell(toRow, toColumn);

        if (fromCell.isEmpty() || !toCell.isEmpty())
            return false;

        Chess chess = fromCell.getChess();

        fromCell.setChess(null);
        
        toCell.setChess(chess);

        return true;
    }

    public ArrayList<Cell> getNeighbors(int row, int column) {
        HexPosition position = getCell(row, column).getHexPosition();

        int[][] directions = {
            {1, 0},
            {1, -1},
            {0, -1},
            {-1, 0},
            {-1, 1},
            {0, 1}
        };

        ArrayList<Cell> neighbors = new ArrayList<>(6);

        for (int[] direction : directions) {
            HexPosition neighborPosition = new HexPosition(
                position.q() + direction[0],
                position.r() + direction[1]
            );

            int neighborRow = neighborPosition.r();
            int neighborColumn = neighborPosition.getColumn();

            if (isValidCell(neighborRow, neighborColumn)) {
                neighbors.add(getCell(neighborRow, neighborColumn));
            }
        }

        return neighbors;
    }

    public int getDistance(int fromRow, int fromColumn, int toRow, int toColumn) {
        HexPosition fromPosition = getCell(fromRow, fromColumn).getHexPosition();
        HexPosition toPosition = getCell(toRow, toColumn).getHexPosition();

        return fromPosition.distanceTo(toPosition);
    }

    public ArrayList<Cell> getCellsInRange(int row, int column, int range) {
        if (range < 0)
            throw new IllegalArgumentException("Range cannot be negative");

        Cell origin = getCell(row, column);
        HexPosition position = origin.getHexPosition();

        ArrayList<Cell> result = new ArrayList<>();

        for (int r = 0; r < HEIGHT; r++) {
            for (int c = 0; c < WIDTH; c++) {
                Cell cell = cells[r][c];
                
                if (position.distanceTo(cell.getHexPosition()) <= range)
                    result.add(cell);
            }
        }

        return result;
    }

    public ArrayList<Cell> getEmptyCells() {
        ArrayList<Cell> result = new ArrayList<>();

        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isEmpty())
                    result.add(cell);
            }
        }

        return result;
    }

    public ArrayList<Cell> getCellsBySide(BoardSide side) {
        ArrayList<Cell> result = new ArrayList<>();

        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.getSide() == side)
                    result.add(cell);
            }
        }

        return result;
    }

    public Cell getCellByChess(Chess chess) {
        if (chess == null)
            return null;

        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (Chess.isSame(cell.getChess(), chess))
                    return cell;
            }
        }

        return null;
    }

    public boolean containsChess(Chess chess) {
        return getCellByChess(chess) != null;
    }

    public void swapCells(
        int firstRow,
        int firstColumn,
        int secondRow,
        int secondColumn
    ) {
        Cell first = getCell(firstRow, firstColumn);
        Cell second = getCell(secondRow, secondColumn);

        Chess temp = first.getChess();

        first.setChess(second.getChess());
        second.setChess(temp);
    }

    public void clear() {
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                cell.setChess(null);
            }
        }
    }
}
