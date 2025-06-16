Problem: [Longest Common Substring](https://www.geeksforgeeks.org/problems/longest-common-substring1452/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
        
    public int bottomUpSolution(String s1, String s2) {
        int lena = s1.length();
        int lenb = s2.length();
        
        int [][] tab = new int[lena + 1][lenb +1];
        
        for(int i=0;i<=lena;i++) {
            for(int j=0;j<=lenb;j++) {
                if(i == 0 || j == 0) tab[i][j] = 0;
                else if(s1.charAt(i-1) == s2.charAt(j-1))
                    tab[i][j] = tab[i-1][j-1] + 1;
                else 
                    tab[i][j] = 0;
            }
        }
        
        int max = 0;
        for(int i=0;i<=lena;i++) 
            for(int j=0;j<=lenb;j++)
                max = Math.max(max, tab[i][j]);
        
        return max;
    }
    
    
    public int longestCommonSubstr(String s1, String s2) {
        // code here
        
        return bottomUpSolution(s1, s2);
    }
}