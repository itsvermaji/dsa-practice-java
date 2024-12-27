Problem: [Implement Upper Bound](https://www.naukri.com/code360/problems/implement-upper-bound_8165383?utm_source=youtube&utm_medium=affiliate&utm_campaign=codestudio_Striver_BinarySeries&leftPanelTabValue=SUBMISSION)

```java
public class Solution {
    public static int upperBound(int []arr, int x, int n){
        // Write your code here.

        int idx = n;

        int l = 0, r = n-1;
        while(l < r) {
            int mid = (l + r)/2;
            if(x < arr[mid]) {
                r = mid;
                idx = mid;
            } else {
                l = mid + 1;
            }
        }

        return arr[l] > x ? l : idx;
    }
}
