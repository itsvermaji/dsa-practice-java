Problem: [Aggressive Cows](https://www.geeksforgeeks.org/problems/aggressive-cows/1#)

```java
class Solution {
    
    public static int getPlacableCows(int [] stalls, int dist) {
        int count = 1;
        int pre = stalls[0];
        
        for(int i=1;i<stalls.length;i++) {
            if(stalls[i] - pre >= dist) {
                count++;
                pre = stalls[i];
            }
        }
        
        return count;
    }
    
    public static int aggressiveCows(int[] stalls, int k) {
        // code here
        int n = stalls.length;
        Arrays.sort(stalls);
        int low = 0, high = stalls[n - 1];
        
        int ans = -1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            int count = getPlacableCows(stalls, mid);
            if(count >= k) {    // dist can be increased
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return ans;
    }
}
```