Problem: [Median in a row-wise sorted Matrix](https://www.geeksforgeeks.org/problems/median-in-a-row-wise-sorted-matrix1527/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    private int upperBound(int [] row, int target) {
        int l = 0, r = row.length - 1, ans = row.length;
        
        while(l <= r) {
            int mid = l + (r - l)/2;
            if(row[mid] <= target) {
                l = mid + 1;
            } else {
                ans = mid;
                r = mid - 1;
            }
        }
        return ans;
    }
    
    private int elementsLessOrEqual(int [][] mat, int target) {
        int count = 0;
        int m = mat.length, n = mat[0].length;
        for(int i=0;i<m;i++) {
            int idx = upperBound(mat[i], target);
            count += idx;
        }
        
        return count;
    }
    
    
    int median(int mat[][]) {
        
        // code here
        int rows = mat.length, cols = mat[0].length;
        
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for(int i=0;i<rows;i++) {
            min = Math.min(min, mat[i][0]);
            max = Math.max(max, mat[i][cols - 1]);
        }
        
        int l = min, r = max;
        int ans = -1;
        while(l <= r) {
            int mid = l + (r - l)/2;
            int lessOrEqual = elementsLessOrEqual(mat, mid);
            if(lessOrEqual < (rows * cols)/2 + 1) {
                l = mid + 1;
            } else {
                ans = mid;
                r = mid - 1;
            }
        }
        
        return ans;
    }
}