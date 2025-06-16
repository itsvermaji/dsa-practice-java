Problem: [Square Root](https://www.geeksforgeeks.org/problems/square-root/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    int floorSqrt(int n) {
        // Your code here
        int l = 0, r = n;
        int ans = -1;
        while(l <= r) {
            int mid = l + (r - l)/2;
            if(mid * mid <= n) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }
}
