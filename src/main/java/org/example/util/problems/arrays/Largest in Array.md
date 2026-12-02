Problem: [Largest in Array](https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1)

```java
class Solution {
    public static int largest(int[] arr) {
        // code here
        
        int max_num = arr[0];
        for(int i=1;i<arr.length;i++) {
            if(arr[i] > max_num) {
                max_num = arr[i];
            }
        }
        
        return max_num;
    }
}
```