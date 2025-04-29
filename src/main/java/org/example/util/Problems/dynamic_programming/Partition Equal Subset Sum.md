Problem: [Partition Equal Subset Sum](https://www.geeksforgeeks.org/problems/subset-sum-problem2014/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    static boolean recUtil(int [] arr, int idx, int sum) {
        if(sum == 0) return true;
        else if(idx == 0) return false;
        
        if(arr[idx - 1] <= sum) {
            return recUtil(arr, idx - 1, sum - arr[idx - 1]) ||
                recUtil(arr, idx - 1, sum);
        }
        
        return recUtil(arr, idx - 1, sum);
    }
    
    static boolean recSolution(int [] arr) {
        int sum = Arrays.stream(arr).sum();
        if(sum % 2 != 0) return false;
        
        return recUtil(arr, arr.length, sum/2);
    }
    
    static boolean bottomUp(int [] arr) {
        int n = arr.length;
        int sum = Arrays.stream(arr).sum();
        if(sum % 2 != 0) return false;
        
        
        boolean [][] tab = new boolean[n + 1][sum/2 + 1];
        
        for(int i=0;i<=n;i++) {
            for(int j=0;j<=sum/2;j++) {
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
        
        return tab[n][sum/2];
    }
    
    static boolean spaceOptimized(int [] arr) {
        int n = arr.length;
        int sum = Arrays.stream(arr).sum();
        if(sum % 2 != 0) return false;
        
        
        boolean [] tab = new boolean[sum/2 + 1];
        
        for(int i=0;i<=n;i++) {
            for(int j=sum/2;j>=0;j--) {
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
        
        return tab[sum/2];
    }
    
    static boolean equalPartition(int arr[]) {
        // code here
        // return recSolution(arr);
        // return bottomUp(arr);
        return spaceOptimized(arr);
    }
}
```