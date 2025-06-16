Problem: [Rod Cutting](https://www.geeksforgeeks.org/problems/rod-cutting0840/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    public int recSolution(int [] price, int len) {
        if(len == 0) return 0;
        if(len == 1) return price[len - 1];
        
        
        int max = price[len - 1];
        for(int i=1;i<len;i++) {
            int tmp = recSolution(price, i) + recSolution(price, len - i);
            max = Math.max(max, tmp);
        }
        
        return max;
    }
    
    public int memoSolution(int [] price, int [] memo, int len) {
        if(len == 0) return 0;
        if(len == 1) return price[len - 1];
        if(memo[len] != -1) return memo[len];
        
        int max = price[len - 1];
        for(int i=1;i<len;i++) {
            int tmp = recSolution(price, i) + recSolution(price, len - i);
            max = Math.max(max, tmp);
        }
        
        return memo[len] = max;
    }
    
    public int bottomUP(int [] price) {
        int n = price.length;
        int [] tab = new int[n+1];
        
        tab[0] = 0; tab[1] = price[0];
        for(int len = 2;len <= n;len++) {
            int max = price[len - 1];
            for(int k=1;k<len;k++) {
                int tmp = tab[k] + tab[len - k];
                max = Math.max(max, tmp);
            }
            
            tab[len] = max;
        }
        
        return tab[n];
    }
    
    public int cutRod(int[] price) {
        // code here
        
        // return recSolution(price, price.length);
        
        /*
        int [] memo = new int[price.length + 1];
        Arrays.fill(memo, -1);
        return memoSolution(price, memo, price.length);
        */
        
        return bottomUP(price);
    }
}
```