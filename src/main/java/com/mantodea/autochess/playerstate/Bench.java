package com.mantodea.autochess.playerstate;

import com.mantodea.autochess.chess.Chess;

public class Bench {
    public static final int CAPACITY = 9;

    private final Chess[] slots = new Chess[CAPACITY];

    public Chess getChess(int index) {
        validateIndex(index);

        return slots[index];
    }

    public boolean isEmpty(int index) {
        return getChess(index) == null;
    }

    public boolean isFull() {
        for (Chess slot : slots) {
            if (slot == null)
                return false;
        }

        return true;
    }

    public boolean containsChess(Chess chess) {
        for (Chess slot : slots) {
            if (Chess.isSame(slot, chess))
                return true;
        }

        return false;
    }

    public boolean placeChess(Chess chess, int index) {
        validateIndex(index);

        if (chess == null || slots[index] != null || containsChess(chess))
            return false;

        slots[index] = chess;
        
        return true;
    }

    public Chess removeChess(int index) {
        validateIndex(index);

        Chess chess = slots[index];

        slots[index] = null;

        return chess;
    }

    public void swapSlots(int firstIndex, int secondIndex) {
        validateIndex(firstIndex);
        validateIndex(secondIndex);

        Chess temp = slots[firstIndex];
        slots[firstIndex] = slots[secondIndex];
        slots[secondIndex] = temp;
    }

    public int getEmptySlotCount() {
        int emptySlotCount = 0;

        for (Chess slot : slots) {
            if (slot == null)
                emptySlotCount++;
        }

        return emptySlotCount;
    }

    public int getChessIndex(Chess chess) {
        for (int index = 0; index < CAPACITY; index++) {
            if (Chess.isSame(slots[index], chess))
                return index;
        }

        return -1;
    }

    public void clear() {
        for (int index = 0; index < CAPACITY; index++)
            slots[index] = null;
    }

    private void validateIndex(int index) {
        if (index < 0 || index >= CAPACITY) {
            throw new IndexOutOfBoundsException(
                "Invalid bench index: " + index
            );
        }
    }
}
