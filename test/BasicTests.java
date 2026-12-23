package test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.Test;

import BubbleSort.BubbleSort;
import InsertionSort.InsertionSort;
import Matrix.SquareMatrixAddition;
import Matrix.SquareMatrixMultiply;
import Matrix.StrassenAlgorithm;
import Matrix.YoungTableau;
import QuickSort.QuickSort;
import Search.LinearSearch.LinearSearch;

public class BasicTests {
    @Test
    public void insertionSort() {
        int[] arr = new int[] {3, 2, 1};
        InsertionSort.insertionSort(arr);
        int[] expectedResult = new int [] { 1, 2, 3 };

        assertArrayEquals(expectedResult, arr);
    }

    @Test
    public void bubbleSort() {
        int[] arr = new int[] {3, 2, 1};
        BubbleSort.bubbleSort(arr);
        int[] expectedResult = new int [] { 1, 2, 3 };

        assertArrayEquals(expectedResult, arr);
    }

    @Test
    public void quickSort() {
        int[] arr = new int[] { 1, 4, 2, 7 };
        QuickSort.quickSort(arr, 0, arr.length - 1);

        int[] expectedArray = new int[] { 1, 2, 4, 7 };

        assertArrayEquals(expectedArray, arr);
    }
    
    @Test
    public void randomizedQuickSort() {
        int[] arr = new int[] { 25, 4, 16, 7, 12, 1, 9, 2 };
        QuickSort.randomizedQuickSort(arr, 0, arr.length - 1);

        int[] expectedArray = new int[] { 1, 2, 4, 7, 9, 12, 16, 25};

        assertArrayEquals(expectedArray, arr);
    }

    @Test
    public void hoareQuickSort() {
        int[] arr = new int[] { 25, 4, 16, 7, 12, 1, 9, 2 };
        QuickSort.hoareQuickSort(arr, 0, arr.length - 1);

        int[] expectedArray = new int[] { 1, 2, 4, 7, 9, 12, 16, 25};

        assertArrayEquals(expectedArray, arr);
    }

    @Test
    public void decreasingQuickSort() {
        int[] arr = new int[] { 1, 4, 2, 7 };
        QuickSort.decreasingQuickSort(arr, 0, arr.length - 1);

        int[] expectedArray = new int[] { 7, 4, 2, 1 };

        assertArrayEquals(expectedArray, arr);;
    }

    @Test
    public void recursiveLinearSearch() {
        int[] arr = new int[] { 1, 4, 2, 7 };
        int numberToFind = 7;

        assertEquals(3, LinearSearch.recursiveLinearSearch(arr, 0, arr.length, numberToFind));
    }

    @Test
    public void matrixMultiply() {
        int[][] matrix1 = { { 1, 5 }, { 2, 3 } };
        int[][] matrix2 = { { 1, 4 }, { 7, 9 } };
        int[][] matrixOfZeros = new int[2][2];


        int[][] expectedMatrix = { { 36, 49 }, { 23, 35 } };

        assertArrayEquals(expectedMatrix, SquareMatrixMultiply.squareMatrixMultiply(matrix1, matrix2, matrixOfZeros, 2));
    }

    @Test
    public void matrixMultiplyRecursive() {
        int[][] matrix1 = { { 1, 5 }, { 2, 3 } };
        int[][] matrix2 = { { 1, 4 }, { 7, 9 } };
        int[][] matrixOfZeros = new int[2][2];


        int[][] expectedMatrix = { { 36, 49 }, { 23, 35 } };
        assertArrayEquals(expectedMatrix, SquareMatrixMultiply.squareMatrixMultiplyRecursive(matrix1, matrix2, matrixOfZeros, 2));
    }

    @Test
    public void squareMatrixMultiplyRecursiveGeneralized() {
        int[][] matrix1 = { { 1, 5, 3 }, { 2, 3, 6 }, { 7, 8, 4 } };
        int[][] matrix2 = { { 1, 4, 9 }, { 7, 9, 2 }, { 1, 8, 4 } };

        int[][] expectedMatrix = { { 39, 73, 31}, { 29, 83, 48}, { 67, 132, 95} };

        assertArrayEquals(expectedMatrix, SquareMatrixMultiply.squareMatrixMultiplyRecursiveGeneralized(matrix1, matrix2, 3));
    }

    @Test
    public void squareMatrixAdditionRecursive(){
        int[][] matrix1 = { { 1, 5 }, { 2, 3 } };
        int[][] matrix2 = { { 1, 4 }, { 7, 9 } };
        int[][] resultMatrix = new int[2][2];

        SquareMatrixAddition.squareMatrixAdditionRecursive(matrix1, matrix2, resultMatrix, 0 , 0, 2);

        int[][] expectedMatrix = { { 2, 9 }, { 9, 12 } };

        assertArrayEquals(expectedMatrix, resultMatrix);
    }

    @Test
    public void strassenAlgorithmRecursive() {
        int[][] matrix1 = { { 1, 5 }, { 2, 3 } };
        int[][] matrix2 = { { 1, 4 }, { 7, 9 } };
        int[][] resultMatrix = new int[2][2];

        StrassenAlgorithm.multiplyAndAdd(matrix1, matrix2, resultMatrix, 2);

        int[][] expectedMatrix = { { 36, 49 }, { 23, 35 } };

        assertArrayEquals(expectedMatrix, resultMatrix);
    }

    @Test
    void createYoungTableau() {
        int[] array = { 9, 16, 3, 2, 4, 8, 5, 14, 12 };

        int[][] youngTableau = YoungTableau.create(4, 4, array);

        int[][] expectedYoungTableau = {
            {2, 3, 4, 5},
            {8, 9, 12, 14},
            {16, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}
        };

        assertArrayEquals(expectedYoungTableau, youngTableau);
    }

    @Test
    void extractMinFromYoungTableau() {
        int[] array = { 9, 16, 3, 2, 4, 8, 5, 14, 12 };

        int[][] youngTableau = YoungTableau.create(4, 4, array);

        int min = YoungTableau.extractMin(youngTableau);

        int[][] expectedYoungTableau = {
            {3, 4, 5, 14},
            {8, 9, 12, Integer.MAX_VALUE},
            {16, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}
        };

        assertEquals(min, 2);
        assertArrayEquals(expectedYoungTableau, youngTableau);
    }

    @Test
    void insertIntoYoungTableau() {
        int[] array = { 9, 16, 3, 2, 4, 8, 5, 14, 12 };

        int[][] youngTableau = YoungTableau.create(4, 4, array);
        YoungTableau.insert(youngTableau, 7);

        int[][] expectedYoungTableau = {
            {2, 3, 4, 5},
            {7, 9, 12, 14},
            {8, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE},
            {16, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}
        };

        assertArrayEquals(expectedYoungTableau, youngTableau);
    }

    @Test
    void isStoredInYoungTableau() {
        int[] array = { 9, 16, 3, 2, 4, 8, 5, 14, 12 };

        int[][] youngTableau = YoungTableau.create(4, 4, array);
        
        assertEquals(false, YoungTableau.isStored(youngTableau, 17));
    }

    @Test
    void shouldThrowInInsertIfYoungTableauIsFull() {
        int[] array = { 9, 16, 3, 2, 4, 8, 5, 14, 12, 19, 31, 7, 22, 27, 18, 33 };

        int[][] youngTableau = YoungTableau.create(4, 4, array);

        assertThrows(IllegalStateException.class,
            () -> YoungTableau.insert(youngTableau, 7)
        );
    }
}
