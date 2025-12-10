package Assignment08.Question01;


import java.util.Arrays;

public class Tester {

    public static void main(String[] args) {

        // 1-based indexing array (arr[0] unused)
        int arr[] = {0, 6, 14, 3, 26, 8, 18, 21, 9, 5};

        System.out.println("Array before sort: " + Arrays.toString(arr));

        // heapSize = number of actual elements = arr.length - 1
        HeapSortDescending h = new HeapSortDescending(arr.length - 1);

        h.heapSort(arr);

        System.out.println("Array after descending heap sort: " + Arrays.toString(arr));
    }
}
