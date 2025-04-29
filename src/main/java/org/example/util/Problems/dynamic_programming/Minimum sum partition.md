Problem: [Minimum sum partition](https://www.geeksforgeeks.org/problems/minimum-sum-partition3317/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    public int tabularApproach(int [] arr) {
        int n = arr.length;
        int sum = Arrays.stream(arr).sum();
        boolean [][] tab = new boolean[n+1][sum + 1];
        for(int i=0;i<=n;i++) Arrays.fill(tab[i], false);
        
        for(int idx = 0; idx <= n; idx++) {
            for(int s = 0; s <= sum; s++) {
                if(s == 0) tab[idx][s] = true;
                else if(idx == 0) tab[idx][s] = false;
                else if(s < arr[idx - 1]) {
                    tab[idx][s] = tab[idx- 1][s];
                }
                else {
                    tab[idx][s] = tab[idx-1][s - arr[idx - 1]] || 
                                    tab[idx-1][s];
                }
            }
        }
        
        int ans = sum;
        for(int i=0;i<=sum;i++) {
            if(tab[n-1][i]) {   // this sum is possible
                ans = Math.min(ans, Math.abs(2 * i - sum));
            }
        }
        
        return ans;
    }
    

    public int minDifference(int arr[]) {
        // Your code goes here
        
        return tabularApproach(arr);
    }
}
```