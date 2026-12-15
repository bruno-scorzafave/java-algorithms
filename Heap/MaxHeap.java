package Heap;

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
            swap(index, largest);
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

            swap(index, largest);
        }
    }

    @Override
    public void insert(int key) {
        insert(key, -1);
    }

    public void insert(int key, int list) {
        if (list != -1 && lists == null) {
            lists = new int[heap.length];
        }

        increaseHeapSize();
        heap[size - 1] = Integer.MIN_VALUE;
        heapifyUp(size - 1, key, list);
    }

    @Override
    public void heapifyUp(int index, int key) {
        heapifyUp(index, key, -1);
    }

    public void heapifyUp(int index, int key, int list) {
        if (list != -1 && lists == null) {
            lists = new int[heap.length];
        }

        int parentIndex = parent(index);

        while (index > 0 && heap[parentIndex] < key) {
            heap[index] = heap[parentIndex];
            if (lists != null) {
                lists[index] = lists[parentIndex];
            }
            index = parentIndex;
            parentIndex = parent(index);
        }

        heap[index] = key;
        if (lists != null) {
            lists[index] = list;
        }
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

    public int extractMax() {
        int max = maxHeapMaximum();
        
        if (size >= 1) {
            heap[0] = heap[size - 1];
            
            if (lists != null) {
                lists[0] = lists[size - 1];
            }

            decreaseHeapSize();
            heapify(0);
        }

        return max;
    }

    public int[] extractMaxEntry() {
        int maxKey = maxHeapMaximum();
        int maxList = (lists != null) ? lists[0] : -1;

        if (size >= 1) {
            heap[0] = heap[size - 1];
            
            if (lists != null) {
                lists[0] = lists[size - 1];
            }

            decreaseHeapSize();
            heapify(0);
        }

        return new int[]{maxKey, maxList};
    }
}
