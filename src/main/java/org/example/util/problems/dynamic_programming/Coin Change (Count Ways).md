Problem: [Coin Change (Count Ways)](https://www.geeksforgeeks.org/problems/coin-change2448/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    public int recSolution(int [] coins, int idx, int sum) {
        if(sum == 0) return 1;
        if(idx == 0) return 0;
        
        if(coins[idx - 1] > sum) {  // skip it
            return recSolution(coins, idx - 1, sum);
        }
        
        return recSolution(coins, idx - 1, sum) + 
            recSolution(coins, idx, sum - coins[idx - 1]);
    }
    
    public int bottomUP(int [] coins, int sum) {
        int n = coins.length;
        int [][] tab = new int[n+1][sum + 1];
        
        for(int i=0;i<=n;i++) {
            for(int j=0;j<=sum;j++) {
                if(j == 0) tab[i][j] = 1;
                else if(i == 0) tab[i][j] = 0;
                else if(coins[i-1] > j) {
                    tab[i][j] = tab[i-1][j];
                } else {
                    tab[i][j] = tab[i-1][j] + tab[i][j - coins[i - 1]];
                }
            }
        }
        
        return tab[n][sum];
    }
    
    public int spaceOptimized(int [] coins, int sum) {
        int n = coins.length;
        
        int [] pre = new int[sum + 1];
        int [] curr = new int[sum + 1];
        // int [] tab = new int[n+1][sum + 1];
        
        for(int i=1;i<=n;i++) {
            for(int j=0;j<=sum;j++) {
                if(j == 0) curr[j] = 1;
                else if(i == 0) curr[j] = 0;
                else if(coins[i-1] > j) {
                    curr[j] = pre[j];
                } else {
                    curr[j] = pre[j] + curr[j - coins[i - 1]];
                }
            }
            
            pre = curr.clone();
        }
        
        return curr[sum];
    }
    
    public int count(int coins[], int sum) {
        // code here.
        // return recSolution(coins, coins.length, sum);
        
        // return bottomUP(coins, sum);
        return spaceOptimized(coins, sum);
    }
}
```