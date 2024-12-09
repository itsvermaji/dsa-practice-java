Problem: [Longest Bitonic subsequence](https://www.geeksforgeeks.org/problems/longest-bitonic-subsequence0824/1)

```java
class Solution {
    private static int bitonicStack(int [] nums, int n) {
        int [] lis = new int[n];
        int [] lds = new int[n];
        Arrays.fill(lis, 1);
        Arrays.fill(lds, 1);

        for(int idx=0;idx<n;idx++) {
            int max = 1;
            for(int i=0;i<idx;i++) {
                if(nums[i] < nums[idx]) {
                    int tmp = 1 + lis[i];
                    max = Math.max(tmp, max);
                }
                
            }
            lis[idx] = max;
        }
        
        
        for(int idx = n-1;idx >= 0; idx--) {
            int max = 1;

            for(int i=n-1; i> idx; i--) {
                if(nums[idx] > nums[i]) {
                    int tmp = 1 + lds[i];
                    max = Math.max(tmp, max);
                }

            }
            
            lds[idx] = max;
        }
        
        int res = 0;
        for(int i=0;i<n;i++) {
            // System.out.print(lis[i] + " " + lds[i]);
            // System.out.println();
            if(lis[i] == 1 || lds[i] == 1) continue;
            
            res = Math.max(res, lis[i] + lds[i] - 1);   // -1 for repeated ith number
        }
        
        
        return res;
    }
    
    public static int LongestBitonicSequence(int n, int[] nums) {
        // code here
        return bitonicStack(nums, n);
    }
}
