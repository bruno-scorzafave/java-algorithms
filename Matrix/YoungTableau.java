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
        int right = row < tableau.length - 1 ? tableau[row + 1][column] : Integer.MAX_VALUE;
        int under = column < tableau[0].length ? tableau[row][column + 1] : Integer.MAX_VALUE;
        int smallest = tableau[row][column];

        boolean isRightTheSmallest = false;

        if (smallest > right) {
            smallest = right;
            isRightTheSmallest = true;
        }
        if (smallest > under && right > under) {
            smallest = under;
            isRightTheSmallest = false;
        }

        if (smallest != tableau[row][column]) {
            if (isRightTheSmallest) {
                tableaufy(tableau, row++, column);
            } else {
                tableaufy(tableau, row, column++);
            }
        }

    }

    public void matrixSwap(int[][] matrix, int row1, int column1, int row2, int column2) {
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
}
