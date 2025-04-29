```java
class BubbleSort {
    public static void sort() {
        int [] vals = {3,28,3,3,5,2,8,99,98,32};

        for(int i=0;i<vals.length-1;i++) {
            for(int j=i+1;j<vals.length;j++) {
                if(vals[i] > vals[j]) { // swap
                    int tmp = vals[j];
                    vals[j] = vals[i];
                    vals[i] = tmp;
                }
            }
        }

        System.out.println(Arrays.toString(vals));
    }
}
```