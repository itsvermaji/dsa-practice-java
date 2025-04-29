Problem: [Knapsack with Duplicate Items](https://www.geeksforgeeks.org/problems/knapsack-with-duplicate-items4201/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
// User function Template for Java

class Solution {
    
    static int recApproach(int val[], int [] wt, int capacity, int idx) {
        if(idx < 0) return 0;
        
        
        
        if(capacity < wt[idx])
            return recApproach(val, wt, capacity, idx-1);
        
        return Math.max(val[idx] + recApproach(val, wt, capacity - wt[idx], idx),
                recApproach(val, wt, capacity, idx - 1));
    }
    
    
    static int bottomUpSolution(int val[], int [] wt, int capacity) {
        int n = val.length;
        
        int [][] tab = new int[n+1][capacity + 1];
        
        for(int i=0;i<=n;i++) {
            for(int j=0;j<=capacity;j++) {
                if(i == 0 || j == 0) 
                    tab[i][j] = 0;
                else if(j < wt[i-1])
                    tab[i][j] = tab[i-1][j];
                else {
                    tab[i][j] = Math.max(val[i-1] + tab[i][j - wt[i - 1]], tab[i - 1][j]);
                }
            }
        }
        
        return tab[n][capacity];
    }
    
    static int spaceOptimization(int val[], int [] wt, int capacity) {
        int n = val.length;
        
        int [] tab = new int[capacity + 1];
        
        for(int i=0;i<=n;i++) {
            for(int j=0;j<=capacity;j++) {
                if(i == 0 || j == 0) 
                    tab[j] = 0;
                else if(j < wt[i-1]) continue;
                else {
                    tab[j] = Math.max(val[i-1] + tab[j - wt[i - 1]], tab[j]);
                }
            }
        }
        
        return tab[capacity];
    }
    
    
    static int knapSack(int val[], int wt[], int capacity) {
        // code here
        // recApproach(val, wt, capacity, val.length - 1);
        // bottomUpSolution(val, wt, capacity);
        return spaceOptimization(val, wt, capacity);
    }
}
```