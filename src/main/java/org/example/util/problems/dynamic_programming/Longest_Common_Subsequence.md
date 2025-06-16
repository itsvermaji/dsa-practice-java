Problem statement: 
[1143. Longest Common Subsequence
](https://leetcode.com/problems/longest-common-subsequence/description/)


```java
class Solution {

    int rec(String text1, String text2, int idx1, int idx2) {
        if(idx1 < 0 || idx2 < 0) return 0;

        if(text1.charAt(idx1) != text2.charAt(idx2)) {
            return Math.max(rec(text1, text2, idx1-1, idx2), rec(text1, text2, idx1, idx2 - 1));
        }

        return 1 + rec(text1, text2, idx1 - 1, idx2 - 1);
    }

    int optimizedSol(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        int [][] tab = new int[n+1][m+1];

        for(int i=0;i<=n;i++)
            Arrays.fill(tab[i], 0);

        for(int idx1=0;idx1<=n;idx1++) {
            for(int idx2=0;idx2<=m;idx2++) {
                if(idx1 == 0 || idx2 == 0) continue;

                if(text1.charAt(idx1-1) == text2.charAt(idx2-1)) {
                    tab[idx1][idx2] = 1 + tab[idx1 - 1][idx2 - 1];
                } else {
                    tab[idx1][idx2] = Math.max(tab[idx1 - 1][idx2], tab[idx1][idx2 - 1]);
                }

            }
        }

        return tab[n][m];
    }

    public int longestCommonSubsequence(String text1, String text2) {
        return optimizedSol(text1, text2);
    }

}