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
    public void insert(int value) {
        increaseHeapSize();
        heap[size - 1] = value;
        heapifyUp(size - 1);
    }

    @Override
    public void heapifyUp(int index) {
        int parentIndex = parent(index); // Get the parent index
        while (index > 0 && heap[index] > heap[parentIndex]) {
            // Swap the current node with its parent
            Utils.swap(heap, index, parentIndex);
            // Move up to the parent
            index = parentIndex;
            parentIndex = parent(index);
        }
    }

    public void heapifyDown(int index) {
        int left = leftChild(index);
        int right = rightChild(index);
        int largest = index;
        
        while ((left < size && right < size) && (heap[left] > heap[index] || heap[right] > heap[index])) {
            if (heap[left] > heap[largest]) {
                largest = left;
            }
            if (heap[right] > heap[largest]) {
                largest = right;
            }
            
            Utils.swap(heap, index, largest);

            index = largest;
            left = leftChild(index);
            right = rightChild(index);
        }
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
