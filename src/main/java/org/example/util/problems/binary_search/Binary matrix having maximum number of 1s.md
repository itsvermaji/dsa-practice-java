Problem: [Binary matrix having maximum number of 1s](https://www.geeksforgeeks.org/problems/binary-matrix-having-maximum-number-of-1s--170647/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    private int countOnes(int [] row) {
        int l = 0, r = row.length - 1, ans = row.length;
        
        while(l <= r) {
            int mid = (l + r)/2;
            if(row[mid] == 0) {
                l = mid + 1;
            } else {
                ans = mid;
                r = mid - 1;
            }
        }
        
        return row.length - ans;
    }
    
    
    public int[] findMaxRow(int mat[][], int N) {
        // code here
        int idx = 0, count = 0;
        for(int i=0;i<N;i++) {
            int tmp = countOnes(mat[i]);
            
            if(tmp > count) {
                count = tmp;
                idx = i;
            }
        }
        
        return new int[] {idx, count};
    }
};