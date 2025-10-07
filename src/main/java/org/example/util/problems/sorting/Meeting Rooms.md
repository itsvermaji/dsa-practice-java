Problem: [Meeting Rooms](https://www.geeksforgeeks.org/problems/attend-all-meetings/1#)

```java
class Solution {
    static boolean canAttend(int[][] arr) {
        // code here
        Comparator<int[]> compr = Comparator.comparingInt(k -> k[1]);
        Arrays.sort(arr, compr);
        
        int end = arr[0][1];
        for(int i=1;i<arr.length;i++) {
            if(arr[i][0] < end)
                return false;
                
            end = arr[i][1];
        }
        
        return true;
    }
}
```