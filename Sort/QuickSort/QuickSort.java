package QuickSort;

import java.util.concurrent.ThreadLocalRandom;

import Utils.Utils;

public class QuickSort {
    public static void quickSort(int[] arr, int start, int end) {
        if (start > end) {
            return;
        }
        int dividingPoint = partition(arr, start, end);
        quickSort(arr, start, dividingPoint - 1);
        quickSort(arr, dividingPoint + 1, end);
    }

    public static int partition(int[] arr, int start, int end) {
        int pivot = arr[end];
        int lowSideIndex = start - 1;
        
        for (int j = start; j < end; j++) {
            if (arr[j] <= pivot) {
                lowSideIndex++;
                Utils.swap(arr, lowSideIndex, j);
            }
        }

        int newPivot = lowSideIndex + 1;
        Utils.swap(arr, newPivot, end);
        
        return newPivot;
    }

    public static void decreasingQuickSort(int[] arr, int start, int end) {
        if (start > end) {
            return;
        }
        int dividingPoint = decreasingPartition(arr, start, end);
        decreasingQuickSort(arr, start, dividingPoint - 1);
        decreasingQuickSort(arr, dividingPoint + 1, end);
    }

    public static int decreasingPartition(int[] arr, int start, int end) {
        int pivot = arr[end];
        int lowSideIndex = start - 1;
        
        for (int j = start; j < end; j++) {
            if (arr[j] >= pivot) {
                lowSideIndex++;
                Utils.swap(arr, lowSideIndex, j);
            }
        }

        int newPivot = lowSideIndex + 1;
        Utils.swap(arr, newPivot, end);
        
        return newPivot;
    }

    public static void randomizedQuickSort(int[] arr, int start, int end) {
        if (start > end) {
            return;
        }
        int dividingPoint = randomizedPartition(arr, start, end);
        randomizedQuickSort(arr, start, dividingPoint - 1);
        randomizedQuickSort(arr, dividingPoint + 1, end);
    }

    public static int randomizedPartition(int[] arr, int start, int end) {
        int i = ThreadLocalRandom.current().nextInt(start, end + 1);
        Utils.swap(arr, end, i);
        return partition(arr, start, end);
    }

    public static void hoareQuickSort(int[] arr, int start, int end) {
        if (start > end) {
            return;
        }
        int dividingPoint = hoarePartition(arr, start, end);
        hoareQuickSort(arr, start, dividingPoint - 1);
        hoareQuickSort(arr, dividingPoint + 1, end);
    }

    public static int hoarePartition(int[] arr, int start, int end) {
        int x = arr[start];
        int i = start - 1;
        int j = end + 1;

        while (true) {
            do {
                j--;
            } while (arr[j] > x);
            do {
                i++;
            } while (arr[i] < x);

            if (i < j) {
                Utils.swap(arr, i, j);
            } else {
                return j;
            }
        }
    }
}
