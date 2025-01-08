Problem: [Travelling Salesman Problem](https://www.geeksforgeeks.org/problems/travelling-salesman-problem2732/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
Solution
class Solution {
    private int intMax = (int) 1e6;
    int [][] memo;
    
    private int recApproach(int [][] cost, int mask, int lastCity) {
        if(mask == 0) return cost[lastCity][0];
        if(memo[lastCity][mask] != -1) return memo[lastCity][mask];
        
        int n = cost.length;
        int ans = intMax;
        for(int i=1;i<n;i++) {
            if((mask & (1 << i)) > 0) {
                int tmp = cost[lastCity][i] + recApproach(cost, mask ^ (1 << i), i);
                ans = Math.min(ans, tmp);
            }
        }
        
        return memo[lastCity][mask] = ans;
    }
    
    public int tsp(int[][] cost) {
        // Code here
        int n = cost.length;
        if(n == 1) return cost[0][0];
    
        memo = new int[n][1 << n];
        for(int i=0;i<n;i++) {
            Arrays.fill(memo[i], -1);
        }
        int mask = 0;
        for(int i=1;i<cost.length;i++) 
            mask |= (1 << i);
        
        int ans = intMax;
        for(int i=1;i<n;i++) {
            int tmp = cost[0][i] + recApproach(cost, mask ^ (1 << i), i);
            ans = Math.min(ans, tmp);
        }
        
        return ans;
    }
}