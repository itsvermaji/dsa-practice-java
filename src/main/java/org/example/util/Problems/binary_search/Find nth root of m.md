Problem: [Find nth root of m](https://www.geeksforgeeks.org/problems/find-nth-root-of-m5843/1)

```java
class Solution {
    public int nthRoot(int n, int m) {
        // code here
        int maxNum = 1;
        for(int i=2;Math.pow(i, n) <= m; i++) {
            maxNum = i;
        }
        
        int l = 1, r = maxNum + 1;
        int ans = -1;
        while(l <= r) {
            int mid = l + (r - l)/2;
            if(Math.pow(mid, n) <= m) { // potential solution
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        
        return Math.pow(ans, n) == (double) m ? ans : -1;
    }
}
```