Problem: [Subset Sum Problem](https://www.geeksforgeeks.org/problems/subset-sum-problem-1611555638/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    static boolean recApproach(int [] arr, int idx, int sum) {
        if(sum == 0) return true;
        if(idx == 0) return false;
        
        // wither take it or leave it
        if(arr[idx-1] <= sum) {
            return recApproach(arr, idx - 1, sum - arr[idx - 1]) || 
                recApproach(arr, idx - 1, sum);
        }
        
        return recApproach(arr, idx - 1, sum);
    }
    
    // time: O(n * sum), space O(n * sum)
    static boolean dpApproach(int [] arr, int sum) {
        int n = arr.length;
        boolean [][] tab = new boolean[n+1][sum+1];
        
        for(int i=0;i<=n;i++) {
            for(int j=0;j<=sum;j++) {
                if(j == 0) tab[i][j] = true;
                else if(i == 0) tab[i][j] = false;
                else if(arr[i - 1] <= j) {
                    tab[i][j] = tab[i-1][j - arr[i - 1]] ||
                        tab[i-1][j];
                } else {
                    tab[i][j] = tab[i-1][j];
                }
            }
        }
        
        return tab[n][sum];
    }
    
    // time: O(n * sum), space O(sum)
    static boolean spaceOptimized(int [] arr, int sum) {
        int n = arr.length;
        boolean [] tab = new boolean[sum+1];
        
        for(int i=0;i<=n;i++) {
            for(int j=sum;j>=0;j--) {
                if(j == 0) tab[j] = true;
                else if(i == 0) tab[j] = false;
                else if(arr[i - 1] <= j) {
                    tab[j] = tab[j - arr[i - 1]] ||
                        tab[j];
                } else {
                    tab[j] = tab[j];
                }
            }
        }
        
        return tab[sum];
    }

    static Boolean isSubsetSum(int arr[], int sum) {
        // code here
        // System.out.println(recApproach(arr, arr.length, sum));
        // return dpApproach(arr, sum);
        return spaceOptimized(arr, sum);
    }
}
```