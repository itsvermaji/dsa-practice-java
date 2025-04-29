Problem: [Dice throw](https://www.geeksforgeeks.org/problems/dice-throw5349/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {

    static int recSolution(int m, int idx, int sum) {
        if(sum == 0 && idx == 0) return 1;
        if(idx == 0 || sum == 0) return 0;
        
        int ans = 0;
        for(int i=1;i<=m;i++) {
            ans += recSolution(m, idx - 1, sum - i);
        }

        return ans;
    }
    
    static int dpSolution(int m, int n, int sum) {
        int [][] tab = new int[n+1][sum + 1];
        
        for(int i=0;i<=n;i++) {
            for(int j=0;j<=sum;j++) {
                if(i == 0 && j == 0) tab[i][j] = 1;
                else if(i == 0 || j == 0) tab[i][j] = 0;
                else {
                    int ans = 0;
                    for(int k=1;k<=m;k++) {
                        if(k > j) break;
                        ans += tab[i-1][j - k];
                    }
                    
                    tab[i][j] = ans;
                }
            }
        }
        
        // for(int i=0;i<=n;i++) {
        //     for(int j=0;j<=sum;j++) {
        //         System.out.print(tab[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        
        return tab[n][sum];
    }
    
    static int noOfWays(int m, int n, int x) {
        // code here
        
        // return recSolution(m, n, x);
        return dpSolution(m, n, x);
    }
}
```