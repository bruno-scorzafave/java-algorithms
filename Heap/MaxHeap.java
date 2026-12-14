package Heap;

import Utils.Utils;

public class MaxHeap extends Heap {
    public MaxHeap(int maxSize, int[] arr) {
        super(maxSize, arr);
    }

    @Override
    public void heapify(int index) {
        int left = leftChild(index);
        int right = rightChild(index);
        int largest = index;

        if (left < size && heap[left] > heap[largest]) {
            largest = left;
        }

        if (right < size && heap[right] > heap[largest]) {
            largest = right;
        }

        if (largest != index) {
            Utils.swap(heap, index, largest);
            heapify(largest);
        }
    }

    public void loopHeapify(int index) {
        int largest = index;

        for (int i = index; i < this.size; i = largest) {
            int left = leftChild(index);
            int right = rightChild(index);

            if (left < size && heap[left] > heap[largest]) {
                largest = left;
            }

            if (right < size && heap[right] > heap[largest]) {
                largest = right;
            }

            if (largest == index) {
                break;
            }

            Utils.swap(heap, index, largest);
        }
    }

    @Override
    public void insert(int key) {
        increaseHeapSize();
        heap[size - 1] = Integer.MIN_VALUE;
        heapifyUp(size - 1, key);
    }

    @Override
    public void heapifyUp(int index, int key) {
        int parentIndex = parent(index);

        while (index > 0 && heap[parentIndex] < key) {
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
        if (key > heap[index]) {
            throw new IllegalArgumentException("New key is larger than current key");
        }

        heap[index] = key;
        heapify(index);
    }

    public int maxHeapMaximum() {
        if (size < 1) {
            throw new IllegalStateException("Heap underflow: heap size is " + size);
        }
        return heap[0];
    }

    public int maxHeapExtractMax() {
        int max = maxHeapMaximum();
        
        heap[0] = heap[size - 1];
        decreaseHeapSize();
        if (size >= 1) {
            heapify(0); 
        }

        return max;
    }
}
