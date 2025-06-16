Problem: [Max Sum Subarray of size K](https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1)

```java
class Solution {
    public int maximumSumSubarray(int[] arr, int k) {
        // Code here
        int sum = 0;
        int i = 0;
        while(i < k) sum += arr[i++];
        
        int max = sum;
        while(i < arr.length) {
            sum += arr[i];
            sum -= arr[i-k];
            max = Math.max(sum, max);
            i++;
        }
        
        return max;
    }
}
```