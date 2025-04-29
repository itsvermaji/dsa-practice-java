Problem: [Count number of hops](https://www.geeksforgeeks.org/problems/count-number-of-hops-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
//time: O(n) space: O(1)
class Solution {
    // Function to count the number of ways in which frog can reach the top.
    
    static int recApproach(int n) {
        if(n == 0) return 1;
        if(n == 1) return 1;
        if(n == 2) return 2;
        
        return recApproach(n - 1) + recApproach(n - 2) + recApproach(n - 3);
    }
    
    static int dpSolution(int n) {
        if(n == 0 || n == 1) return 1;
        if(n == 2) return 2;
        
        int a = 1, b = 1, c = 2;
        int ans = 0;
        
        for(int i=3;i<=n;i++) {
            int tmp = a + b + c;
            a = b; b = c; c = tmp;
        }
        
        return c;
    }
    
    static int countWays(int n) {
        // add your code here
        
        // System.out.println(recApproach(n));
        return dpSolution(n);
    }
}
```