package HeapSort;

import Heap.Heap;
import Heap.MaxHeap;
import Utils.Utils;

public class HeapSort {
    public static void heapSort(Heap heap) {
        for (int i = heap.size - 1; i >= 1; i--) {
            Utils.swap(heap.heap, 0, i);
            heap.size--;
            heap.heapify(0);
        }
    }

    public static int[] mergeKSortedLists(int[][] lists) {
        int k = lists.length;
        int total = 0;
        for (int[] list : lists) {
            total += list.length;
        }

        MaxHeap maxHeap = new MaxHeap(0, new int[0]);
        int[] idx = new int[k];

        for (int i = 0; i < k; i++) {
            if (lists[i].length > 0) {
                int lastIndex = lists[i].length - 1;
                maxHeap.insert(lists[i][lastIndex], i);
                idx[i] = lastIndex - 1;
            }
        }

        int[] result = new int[total];
        int r = total - 1;

        while (maxHeap.size > 0) {
            int[] entry = maxHeap.extractMaxEntry();
            int key = entry[0];
            int listIdx = entry[1];
            
            result[r--] = key;

            if (idx[listIdx] >= 0) {
                maxHeap.insert(lists[listIdx][idx[listIdx]--], listIdx);
            }
        }
        
        return result;
    }
}
