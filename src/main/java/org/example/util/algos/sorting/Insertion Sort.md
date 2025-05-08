```java
class InsertionSort {
    public static void sort() {
        int [] vals = {3,28,3,3,5,2,8,99,98,32};

        int n = vals.length;
        for(int i=0;i<n;i++) {
            int j = i;
            int tmp = vals[i];
            while(j > 0 && tmp < vals[j-1]) {
                vals[j] = vals[j-1];
                j--;
            }

            // swap i with j + 1
            vals[j] = tmp;
        }

        System.out.println(Arrays.toString(vals));
    }
}
```