package test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.Test;

import Heap.MaxHeap;
import Heap.MinHeap;
import HeapSort.HeapSort;

public class HeapTests {
    public int[] arr = { 4, 1, 3, 2, 16, 9, 10, 14, 8, 7 };
    MaxHeap maxHeap = new MaxHeap(10, arr);
    MinHeap minHeap = new MinHeap(10, arr);

    @Test
    public void maxHeap() {
        int[] expectedArray = { 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 };

        assertArrayEquals(expectedArray, maxHeap.heap);
    }

    @Test
    public void minHeap() {
        int[] expectedArray = { 1, 2, 3, 4, 7, 9, 10, 14, 8, 16 };

        assertArrayEquals(expectedArray, minHeap.heap);
    }

    @Test
    public void maxHeapSort() {
        HeapSort.heapSort(maxHeap);

        int[] expectedArray = { 1, 2, 3, 4, 7, 8, 9, 10, 14, 16 };

        assertArrayEquals(expectedArray, maxHeap.heap);
    }

    @Test
    public void minHeapSort() {
        HeapSort.heapSort(minHeap);

        int[] expectedArray = { 16, 14, 10, 9, 8, 7, 4, 3, 2, 1 };

        assertArrayEquals(expectedArray, minHeap.heap);
    }

    @Test
    public void maxHeapExtractMax() {
        maxHeap.extractMax();

        int[] expectedArray = { 14, 8, 10, 4, 7, 9, 3, 2, 1 };

        assertArrayEquals(expectedArray, maxHeap.heap);
    }

    @Test
    public void minHeapExtractMinimum() {
        minHeap.extractMinimum();

        int[] expectedArray = { 2, 4, 3, 8, 7, 9, 10, 14, 16 };

        assertArrayEquals(expectedArray, minHeap.heap);
    }

    @Test
    public void maxHeapMaximum() {
        int maximumValue = maxHeap.maxHeapMaximum();

        assertEquals(16, maximumValue);
    }

    @Test
    public void minHeapMinimum() {
        int minimumValue = minHeap.minHeapMinimum();

        assertEquals(1, minimumValue);
    }

    @Test
    public void maxHeapInsert() {
        maxHeap.insert(15);

        int[] expectedArray = { 16, 15, 10, 8, 14, 9, 3, 2, 4, 1, 7 };

        assertArrayEquals(expectedArray, maxHeap.heap);
    }

    @Test
    public void minHeapInsert() {
        minHeap.insert(6);

        int[] expectedArray = { 1, 2, 3, 4, 6, 9, 10, 14, 8, 16, 7 };

        assertArrayEquals(expectedArray, minHeap.heap);
    }

    @Test
    void maxHeapHeapifyDown() {
        maxHeap.heapifyDown(1, 3);

        int[] expectedArray = { 16, 8, 10, 4, 7, 9, 3, 2, 3, 1 };

        assertArrayEquals(expectedArray, maxHeap.heap);

    }

    @Test
    void minHeapHeapifyDown() {
        minHeap.heapifyDown(1, 15);

        int[] expectedArray = { 1, 4, 3, 8, 7, 9, 10, 14, 15, 16 };

        assertArrayEquals(expectedArray, minHeap.heap);
    }

    @Test
    void merge2SortedLists() {
        int[][] lists = new int[2][4];
        lists[0] = new int[]{1, 3, 5, 7};
        lists[1] = new int[]{2, 4, 6, 8};

        int[] sortedList = HeapSort.mergeKSortedLists(lists);

        int[] expectedArray = {1, 2, 3, 4, 5, 6, 7, 8};

        assertArrayEquals(expectedArray, sortedList);
    }

    @Test
    void shouldThrowWhenMaxHeapSizeIsNegative() {
        int[] data = {10, 5, 3};

        assertThrows(
            IllegalArgumentException.class,
            () -> new MaxHeap(-1, data)
        );
    }

    @Test
    void shouldThrowWhenMinHeapSizeIsNegative() {
        int[] data = {10, 5, 3};

        assertThrows(
            IllegalArgumentException.class,
            () -> new MinHeap(-1, data)
        );
    }

    @Test
    void shouldThrowOnMaxHeapMaximumWhenEmpty() {
        MaxHeap emptyHeap = new MaxHeap(0, new int[0]);

        assertThrows(IllegalStateException.class, emptyHeap::maxHeapMaximum);
    }

    @Test
    void shouldThrowOnMinHeapMinimumWhenEmpty() {
        MinHeap emptyHeap = new MinHeap(0, new int[0]);

        assertThrows(IllegalStateException.class, emptyHeap::minHeapMinimum);
    }

    @Test
    void shouldThrowOnMaxHeapHeapifyDownWhenOutOfBounds() {
        assertThrows(IndexOutOfBoundsException.class,
            () -> maxHeap.heapifyDown(10, 2)
        );
    }

    @Test
    void shouldThrowOnMaxHeapHeapifyDownWhenKeyIsLargerThanCurrentKey() {
        assertThrows(IllegalArgumentException.class,
            () -> maxHeap.heapifyDown(5, 16)
        );
    }

    @Test
    void shouldThrowOnMinHeapHeapifyDownWhenOutOfBounds() {
        assertThrows(IndexOutOfBoundsException.class,
            () -> minHeap.heapifyDown(10, 15)
        );
    }

    @Test
    void shouldThrowOnMinHeapHeapifyDownWhenKeyIsSmallerThanCurrentKey() {
        assertThrows(IllegalArgumentException.class,
            () -> minHeap.heapifyDown(5, 2)
        );
    }
}
