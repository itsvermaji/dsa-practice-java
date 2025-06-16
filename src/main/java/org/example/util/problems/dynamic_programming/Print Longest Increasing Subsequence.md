Problem: [Print Longest Increasing Subsequence](https://www.geeksforgeeks.org/problems/printing-longest-increasing-subsequence/0)

```java
class Solution {
    ArrayList<Integer> bottomUp(int [] arr, int n) {
        int [] tab = new int[n];
        int [] preIdx = new int[n];
        Arrays.fill(tab, 1);

        for(int idx=0;idx<n;idx++) {
            int ans = 1;
            preIdx[idx] = -1;

            for(int i= 0; i<idx;i++) {
                if(arr[i] < arr[idx]) {
                    int tmp = tab[i] + 1;
                    
                    if(tmp > ans) {
                        ans = tmp;
                        preIdx[idx] = i;
                    }
                }
            }
            tab[idx] = ans;
        }
        
        /*  printing lis    */
        int max = Integer.MIN_VALUE, idx = -1;
        for(int i=0;i<n;i++)
            if(tab[i] > max) {
                max = tab[i];
                idx = i;
            }
        
        ArrayList<Integer> numbers = new ArrayList<>();
        int num = max;
        while(idx != -1) {
            numbers.add(arr[idx]);
            idx = preIdx[idx];
        }
        Collections.reverse(numbers);
        return numbers;
    }
    
    public ArrayList<Integer> longestIncreasingSubsequence(int n, int arr[]) {
        // Code here
        return bottomUp(arr, n);
    }
}