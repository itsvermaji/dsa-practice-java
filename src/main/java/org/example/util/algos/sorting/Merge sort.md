```java
class MergeSort {

    public static void divide(int [] vals, int l, int r) {
        if(l == r) return;

        int mid = l + (r - l)/2;
        divide(vals, l, mid);
        divide(vals, mid + 1, r);

        int [] tmp = new int[r - l + 1];

        int i=l, j = mid+1, idx = 0;
        while(i <= mid && j <= r) {
            if(vals[i] < vals[j]) {
                tmp[idx++] = vals[i++];
            } else {
                tmp[idx++] = vals[j++];
            }
        }

        while(i <= mid) tmp[idx++] = vals[i++];
        while(j <= r) tmp[idx++] = vals[j++];

        for(int k=l, z = 0;k<=r;)   // copying values
            vals[k++] = tmp[z++];
    }

    public static void sort() {
        int [] vals = {3,28,3,3,5,2,8,99,98,32};

        divide(vals, 0, vals.length-1);

        System.out.println(Arrays.toString(vals));
    }
}
```