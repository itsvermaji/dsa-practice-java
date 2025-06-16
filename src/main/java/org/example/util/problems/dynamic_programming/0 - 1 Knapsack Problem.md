Problem: [0 - 1 Knapsack Problem](https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {

    static int recApproach(int [] wt, int [] val, int W, int idx) {
        if(idx == 0) return 0;

        if(wt[idx -1] <= W) {   // take it or leave it
            return Math.max(val[idx - 1] + recApproach(wt, val, W - wt[idx - 1], idx - 1),
                    recApproach(wt, val, W, idx-1));
        }

        return recApproach(wt, val, W, idx - 1);
    }

    static int dpApproach(int [] wt, int [] val ,int W) {
        int n = val.length;
        int [][] tab = new int[n+1][W + 1];

        for(int i=0;i<=n;i++) {
            for(int j=0;j<=W;j++) {
                if(i == 0) tab[i][j] = 0;
                else if(wt[i-1] <= j) {
                    tab[i][j] = Math.max(val[i - 1] + tab[i-1][j - wt[i-1]],
                            tab[i-1][j]);
                } else {
                    tab[i][j] = tab[i-1][j];
                }
            }
        }

        return tab[n][W];
    }

    static int spaceOptimized(int [] wt, int [] val ,int W) {
        int n = val.length;
        int [] tab = new int[W + 1];

        for(int i=0;i<=n;i++) {
            for(int j=W;j>=0;j--) {
                if(i == 0) tab[j] = 0;
                else if(wt[i-1] <= j) {
                    tab[j] = Math.max(val[i - 1] + tab[j - wt[i-1]], tab[j]);
                } else {
                    tab[j] = tab[j];
                }
            }
        }

        return tab[W];
    }

    static int knapsack(int W, int val[], int wt[]) {
        // code here

        // return recApproach(wt, val, W, wt.length);
        // return dpApproach(wt, val, W);
        return spaceOptimized(wt, val, W);
    }
}
```