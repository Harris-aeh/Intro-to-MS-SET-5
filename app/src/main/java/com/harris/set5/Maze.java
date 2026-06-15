package com.harris.set5;


public class Maze {

    public static final int DOOR_LEFT  = 1;  // bit 0
    public static final int DOOR_RIGHT = 2;  // bit 1
    public static final int DOOR_UP    = 4;  // bit 2
    public static final int DOOR_DOWN  = 8;  // bit 3
    public static final int START_BIT  = 16; // bit 4 —start room, NOT a door


    // [1][0] = 28 (16+12) is start room
    // [1][2] = 0 is the end room.
    public static final int[][] GRID = {
        {10,  8, 10,  9},
        {28,  1,  0, 12},
        {12, 10,  9, 13},
        { 6,  5,  6,  5}
    };

    public static final int ROWS = GRID.length;
    public static final int COLS = GRID[0].length;

    // Find the start room by scanning for START_BIT
    public static int[] findStart() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if ((GRID[r][c] & START_BIT) != 0) {
                    return new int[]{r, c};
                }
            }
        }
        // Fallback to [0][0] if no start marker found
        return new int[]{0, 0};
    }

    // Returns true if the room at (row, col) has a door in the given direction
    // AND the move stays within grid bounds.
    // START_BIT is masked out before checking doors.
    public static boolean canMove(int row, int col, int direction) {
        int doors = GRID[row][col] & 0b1111; // strip START_BIT, keep only door bits
        if ((doors & direction) == 0) return false;

        // Bounds check for the destination cell
        switch (direction) {
            case DOOR_LEFT:  return col - 1 >= 0;
            case DOOR_RIGHT: return col + 1 < COLS;
            case DOOR_UP:    return row - 1 >= 0;
            case DOOR_DOWN:  return row + 1 < ROWS;
        }
        return false;
    }

    // Returns true if the room at (row, col) is the end room (value == 0)
    public static boolean isEndRoom(int row, int col) {
        return GRID[row][col] == 0;
    }
}
