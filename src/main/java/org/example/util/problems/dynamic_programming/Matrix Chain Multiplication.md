Problem: [Matrix Chain Multiplication](https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

### Submission
```java
class Solution {
private static int inf = (int) 1e9;

    static int recSolution(int [] arr, int l, int r) {
        if(r - l == 1) return 0;
        
        int min = inf;
        for(int k=l+1;k<r;k++) {
            int tmp = recSolution(arr, l, k) + recSolution(arr, k, r) + 
                arr[l] * arr[k] * arr[r];
                
            min = Math.min(min, tmp);
        }
        
        return min;
    }
    
    
    static int memoSolution(int [] arr, int [][] memo, int l, int r) {
        if(r - l == 1) return 0;
        if(memo[l][r] != -1) return memo[l][r];
        
        int min = inf;
        for(int k=l+1;k<r;k++) {
            int tmp = recSolution(arr, l, k) + recSolution(arr, k, r) + 
                arr[l] * arr[k] * arr[r];
                
            min = Math.min(min, tmp);
        }
        
        return memo[l][r] = min;
    }
    
    static int bottomUp(int [] arr) {
        int n = arr.length;
        int [][] tab = new int[n][n];
        
        for(int diff = 2; diff < n; diff++) {
            for(int i=0;i<n - diff;i++) {
                int j = i + diff;
                // System.out.println(i + " " + j);
                int min = inf;
                for(int k = i+1;k<j;k++) {
                    int tmp = tab[i][k] + tab[k][j] + arr[i] * arr[k] * arr[j];
                    min = Math.min(min, tmp);
                }
                
                tab[i][j] = min;
            }
            
            // System.out.println();
        }
        
        return tab[0][n-1];
    }
    
    
    static int matrixMultiplication(int arr[]) {
        // code here
        
        // return recSolution(arr, 0, arr.length - 1);
        /*
        int [][] memo = new int[arr.length][arr.length];
        for(int i=0;i<arr.length;i++) Arrays.fill(memo[i], -1);
        return memoSolution(arr, memo, 0, arr.length - 1);
        */
        
        return bottomUp(arr);
    }
}
```

### Submission
```java
class Solution {
private static int [][] memo;

    private static int recApproach(int [] arr, int l, int r) {
        if(r - l == 1) return 0;
        if(r - l == 2) return arr[l] * arr[l+1] * arr[r];
        
        int ans = Integer.MAX_VALUE;
        for(int k=l+1;k<r;k++) {
            int calc = recApproach(arr, l, k) + recApproach(arr, k, r) + arr[l] * arr[k] * arr[r];
            ans = Math.min(ans, calc);
        }
        
        return ans;
    }
    
    private static int memoizedApproach(int [] arr, int l, int r) {
        if(r - l == 1) return 0;
        if(r - l == 2) return arr[l] * arr[l+1] * arr[r];
        if(memo[l][r] != -1) return memo[l][r];
        
        
        int ans = Integer.MAX_VALUE;
        for(int k=l+1;k<r;k++) {
            int calc = recApproach(arr, l, k) + recApproach(arr, k, r) + arr[l] * arr[k] * arr[r];
            ans = Math.min(ans, calc);
        }
        
        return memo[l][r] = ans;
    }
    
    private static int bottomUp(int [] arr) {
        int n = arr.length;
        int [][] tab = new int[n][n];
        for(int i=0;i<n;i++) {
            Arrays.fill(tab[i], 0);
        }

        for(int len = n;len >= 1;len--) {
            for(int i=0;i<len;i++) {
                int j = i + n - len;
                if(i == j || (j - i == 1)) tab[i][j] = 0;
                else if(j - i == 2) tab[i][j] = arr[i] * arr[i+1] * arr[j];
                else {
                    int ans = Integer.MAX_VALUE;
                    for(int k=i+1;k<j;k++) {
                        int calc = tab[i][k] + tab[k][j] + arr[i] * arr[k] * arr[j];
                        ans = Math.min(ans, calc);
                    }
                    tab[i][j] = ans;
                }
                
                // System.out.println(i + " " + j);
            }
        }

        return tab[0][n-1];
    }
    
    
    static int matrixMultiplication(int arr[]) {
        // code here
        /*  recursive approach  */
        // return recApproach(arr, 0, arr.length - 1);
        
        /*  memoization */
        // int n = arr.length;
        // memo = new int[n][n];
        // for(int i=0;i<n;i++)
        //     Arrays.fill(memo[i], -1);
        
        // memoizedApproach(arr, 0, n - 1);
        return bottomUp(arr);
    }
}
```