Problem: [Find Kth Rotation](https://www.geeksforgeeks.org/problems/rotation4723/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    public int findKRotation(List<Integer> arr) {
        // Code here
        int n = arr.size();
        if(arr.get(0) < arr.get(n-1)) 
            return 0;
        
        int l = 0, r = n-1;
        while(r - l > 1) {
            int mid = l + (r - l)/2;
            if(arr.get(l) < arr.get(mid) )
                l = mid;
            else 
                r = mid;
        }
        
        
        return r;
    }
}