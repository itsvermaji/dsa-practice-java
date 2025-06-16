Problem: [K-th element of two Arrays](https://www.geeksforgeeks.org/problems/k-th-element-of-two-sorted-array1317/1)

```java
class Solution {
    public int greaterThanNElements(int a[] ,int [] b, int num) {
        int l = 0, r = a.length - 1;
        int idx1 = -1, idx2 = -1;
        while(l <= r) {
            int mid = l + (r - l)/2;
            if(a[mid] <= num) {
                idx1 = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        
        l = 0;
        r = b.length - 1;
        while(l <= r) {
            int mid = l + (r - l)/2;
            if(b[mid] <= num) {
                idx2 = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        
        return idx1 + idx2 + 2;
    }
    
    public int kthElement(int a[], int b[], int k) {
        // code here
        int l = Math.min(a[0], b[0]);
        int r = Math.max(a[a.length - 1], b[b.length - 1]);
        
        int ans = -1;
        while(l <= r) {
            int mid = l + (r - l)/2;
            
            int pos = greaterThanNElements(a, b, mid);
            
            if(pos <= k - 1) {
                l = mid + 1;
            } else {
                ans = mid;
                r = mid - 1;
            }
            
        }
        
        return ans;
    }
}
```
