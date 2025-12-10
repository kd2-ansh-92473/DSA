package Assignment08.Question01;
public class HeapSortDescending {
    private int heapSize;

    public HeapSortDescending(int size) {
        heapSize = size;
    }

    // Build MIN-HEAP instead of max-heap
    public void heapify(int arr[]) {
        for (int i = heapSize / 2; i >= 1; i--) {
            int pi = i;
            int ci = pi * 2;
            while (ci <= heapSize) {

                // pick MIN CHILD (changed > to <)
                if ((ci + 1) <= heapSize && arr[ci + 1] < arr[ci])
                    ci = ci + 1;

                // parent already smaller than min child -> heap OK
                if (arr[pi] < arr[ci])
                    break;

                // swap parent with min child
                int temp = arr[ci];
                arr[ci] = arr[pi];
                arr[pi] = temp;

                pi = ci;
                ci = pi * 2;
            }
        }
    }

    // Delete heap elements (same logic but min-heap)
    public void deleteHeap(int arr[]) {
        for (int i = 1; i < arr.length; i++) {

            int min = arr[1];
            arr[1] = arr[heapSize];
            arr[heapSize] = min;

            heapSize--;

            int pi = 1;
            int ci = pi * 2;

            while (ci <= heapSize) {

                // pick MIN CHILD (changed > to <)
                if ((ci + 1) <= heapSize && arr[ci + 1] < arr[ci])
                    ci = ci + 1;

                // if parent already <= min child, stop
                if (arr[pi] < arr[ci])
                    break;

                // swap parent with min child
                int temp = arr[ci];
                arr[ci] = arr[pi];
                arr[pi] = temp;

                pi = ci;
                ci = pi * 2;
            }
        }
    }

    public void heapSort(int arr[]) {
        heapify(arr);
        deleteHeap(arr);
    }
}
