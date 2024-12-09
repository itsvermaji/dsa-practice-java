Problem: [Minimum number of deletions and insertions](https://www.geeksforgeeks.org/problems/minimum-number-of-deletions-and-insertions0209/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    private int recApproach(String s1, String s2, int idx1, int idx2) {
        if(idx1 == 0 || idx2 == 0) return idx1 + idx2;
        
        if(s1.charAt(idx1 - 1) == s2.charAt(idx2 - 1)) 
            return recApproach(s1, s2, idx1 - 1, idx2 - 1);
            
            // minimum of deletion or insertion
        return 1 + Math.min(recApproach(s1, s2, idx1-1, idx2), recApproach(s1, s2, idx1, idx2 - 1));
    }
    
    
    private int bottomUpApproach(String s1, String s2) {
        int lena = s1.length();
        int lenb = s2.length();
        
        int [][] tab = new int[lena + 1][lenb + 1];
        
        for(int i=0;i<=lena;i++) {
            for(int j=0;j<=lenb;j++) {
                if(i == 0 || j == 0) tab[i][j] = i + j;
                else if(s1.charAt(i-1) == s2.charAt(j-1)) {
                    tab[i][j] = tab[i-1][j-1];
                } else {
                    tab[i][j] = 1 + Math.min(tab[i-1][j], tab[i][j-1]);
                }
                
            }
        }
        
        return tab[lena][lenb];
    }
    
    
    
    private int spaceOptimization(String s1, String s2) {
        int lena = s1.length();
        int lenb = s2.length();
        
        int [][] tab = new int[2][lenb + 1];
        
        for(int i=0;i<=lenb;i++) {
            tab[0][i] = i;
        }
        
        for(int i=1;i<=lena;i++) {
            for(int j=0;j<=lenb;j++) {
                if(j == 0) tab[1][j] = i + j;
                else if(s1.charAt(i-1) == s2.charAt(j-1)) {
                    tab[1][j] = tab[0][j-1];
                } else {
                    tab[1][j] = 1 + Math.min(tab[0][j], tab[1][j-1]);
                }
            }
            
            for(int j=0;j<=lenb;j++) 
                tab[0][j] = tab[1][j];
        }
        
        return tab[1][lenb];
    }
    
    
    public int minOperations(String s1, String s2) {
        // Your code goes here
        
        // recApproach(s1, s2, s1.length(), s2.length());
        // bottomUpApproach(s1, s2);
        return spaceOptimization(s1, s2);
    }
}