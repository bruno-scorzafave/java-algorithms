package Heap;

public abstract class Heap {
    public int size;
    public int[] heap;

    public Heap(int maxSize, int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Backing array cannot be null");
        }
        if (maxSize < 0 || maxSize > arr.length) {
            throw new IllegalArgumentException(
                "maxSize must be between 0 and " + arr.length + ", got: " + maxSize
            );
        }

        this.size = maxSize;
        this.heap = arr;

        buildHeap();
    }
    
    public int rightChild(int i) {
        return (2*i) + 2;
    }

    public int leftChild(int i) {
        return (2*i) + 1;
    }

    public int parent(int i) {
        return (i - 1)/2;
    }

    public void buildHeap() {
        for (int i = size / 2 - 1; i >= 0; i--) {
            heapify(i);
        }
    }

    public void decreaseHeapSize() {
        size--;
        
        if (size < 0) {
            throw new IllegalStateException("Heap underflow: heap size is " + size);
        }

        int[] newArray = new int[size];

        for (int i = 0; i < size; i++) {
            newArray[i] = heap[i];
        }

        heap = newArray;
    }

    public void increaseHeapSize() {
        size++;
        int[] newArray = new int[size];

        for (int i = 0; i < size - 1; i++) {
            newArray[i] = heap[i];
        }

        heap = newArray;
    }

    public abstract void heapifyUp(int index, int key);

    public abstract void heapifyDown(int index, int key);

    public abstract void heapify(int index);

    public abstract void insert(int key);
}
