```java
class HeapSort {
    public static void heapify(int [] arr, int last, int idx) {
        int largest = idx;
        int left = 2 * idx + 1;
        int right = 2 * idx + 2;

        if(left <= last && arr[left] > arr[largest]) largest = left;
        if(right <= last && arr[right] > arr[largest]) largest = right;

        if(largest != idx) {    // swap, then heapify
            int tmp = arr[idx];
            arr[idx] = arr[largest];
            arr[largest] = tmp;

            heapify(arr, last, largest);
        }
    }

    public static void sort(int [] vals) {
//        int [] vals = {2,3,5,8,29,99,23,2,5};
        // int [] vals = {1, 8, 3, 6, 10};
        int n = vals.length;

        // build max heap
        for(int i=n/2 - 1;i>=0;i--) {
            heapify(vals, n-1, i);
        }

        // System.out.println(Arrays.toString(vals));

        // replace first item with last, and decrement
        // then heapify

        for(int last=n-1;last>0;last--) {
            int tmp = vals[0];
            vals[0] = vals[last];
            vals[last] = tmp;

            heapify(vals, last-1, 0);
        }

        // System.out.println(Arrays.toString(vals));
        // return vals;
    }
}
```