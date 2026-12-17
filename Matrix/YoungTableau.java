package Matrix;

import Heap.MinHeap;

public class YoungTableau {
    public int[][] youngTableau;

    public static int[][] create(int rows, int columns, int[] values) {
        int[][] youngTableau = new int[rows][columns];
        
        MinHeap minHeap = new MinHeap(values.length, values);

        for (int i = 0; i < youngTableau.length; i++) {
            for (int j = 0; j < youngTableau[i].length; j++) {
                if (minHeap.size > 0) {
                    youngTableau[i][j] = minHeap.extractMinimum();
                } else {
                    youngTableau[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        return youngTableau;
    }

    public static void tableaufy(int[][] tableau, int row, int column) {
        int smallest_row = row;
        int smallest_column = column;

        if (column < tableau[0].length - 1 && tableau[row][column + 1] < tableau[smallest_row][smallest_column]) {
            smallest_column++;
        }
        if (row  < tableau.length - 1 && tableau[row + 1][column] < tableau[smallest_row][smallest_column]) {
            smallest_row++;
            smallest_column = column;
        }

        if (smallest_row != row || smallest_column != column) {
            matrixSwap(tableau, row, column, smallest_row, smallest_column);
            tableaufy(tableau, smallest_row, smallest_column);
        }

    }

    public static void insert(int[][] tableau, int value) {
        if (tableau[tableau.length - 1][tableau[0].length - 1] != Integer.MAX_VALUE) {
            throw new IllegalStateException("Young tableau overflow: tableau is full");
        }

        tableau[tableau.length - 1][tableau[0].length - 1] = value;
        tableaufyUp(tableau, tableau.length - 1, tableau[0].length - 1);
    }

    public static void tableaufyUp(int[][] tableau, int row, int column) {
        int startValue = tableau[row][column];

        while (column > 0 && startValue < tableau[row][column - 1]) {
            tableau[row][column] = tableau[row][--column];
        }
        while (row > 0 && startValue < tableau[row - 1][column]) {
            tableau[row][column] = tableau[--row][column];
        }

        tableau[row][column] = startValue;
    }

    public static void matrixSwap(int[][] matrix, int row1, int column1, int row2, int column2) {
        int temp = matrix[row1][column1];
        matrix[row1][column1] = matrix[row2][column2];
        matrix[row2][column2] = temp;
    }

    public static int extractMin(int[][] youngTableau) {
        int min = youngTableau[0][0];

        youngTableau[0][0] = youngTableau[youngTableau.length - 1][youngTableau[0].length - 1];
        tableaufy(youngTableau, 0, 0);

        return min;
    }

    public static int[] youngTableauSort(int[] array, int size) {
        int[][] matrix = new int[size][size];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                matrix[i][j] = Integer.MAX_VALUE;
            }
        }

        for (int i = 0; i < (size^2); i++) {
            YoungTableau.insert(matrix, array[i]);
        }

        for (int i = 0; i < (size^2); i++) {
            array[i] = YoungTableau.extractMin(matrix);
        }

        return array;
    }

    public static boolean isStored(int[][] youngTableau, int value) {
    if (value == Integer.MAX_VALUE) {
        return false; // INF represents empty/nonexistent cells
    }

    int row = 0;
    int col = youngTableau[0].length - 1;

    while (row < youngTableau.length && col >= 0) {
        int current = youngTableau[row][col];
        if (current == value) {
            return true;
        } else if (current > value) {
            col--; // Eliminate current column
        } else {
            row++; // Eliminate current row
        }
    }

    return false;
    }
}
