package Heap;

import Utils.Utils;

public class MinHeap extends Heap {
    public MinHeap(int maxSize, int[] arr) {
        super(maxSize, arr);
    }

    @Override
    public void heapify(int index) {
        int left = leftChild(index);
        int right = rightChild(index);
        int smallest = index;

        if (left < size && heap[left] < heap[smallest]) {
            smallest = left;
        }

        if (right < size && heap[right] < heap[smallest]) {
            smallest = right;
        }

        if (smallest != index) {
            Utils.swap(heap, index, smallest);
            heapify(smallest);
        }
    }

    @Override
    public void insert(int key) {
        increaseHeapSize();
        heap[size - 1] = Integer.MAX_VALUE;
        heapifyUp(size - 1, key);
    }

    @Override
    public void heapifyUp(int index, int key) {
        int parentIndex = parent(index);
        
        while (index > 0 && heap[parentIndex] > key) {
            heap[index] = heap[parentIndex];
            index = parentIndex;
            parentIndex = parent(index);
        }

        heap[index] = key;
    }

    @Override
    public void heapifyDown(int index, int key) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of heap bounds");
        }
        if (key < heap[index]) {
            throw new IllegalArgumentException("New key is smaller than current key");
        }

        heap[index] = key;
        heapify(index);
    }

    public int minHeapMinimum() {
        if (size < 1) {
            throw new IllegalStateException("Heap underflow: heap size is " + size);
        }
        
        return heap[0];
    }

    public int minHeapExtractMinimum() {
        int min = minHeapMinimum();
        
        heap[0] = heap[size - 1];
        decreaseHeapSize();
        if (size >= 1) {
            heapify(0); 
        }

        return min;
    }
}
