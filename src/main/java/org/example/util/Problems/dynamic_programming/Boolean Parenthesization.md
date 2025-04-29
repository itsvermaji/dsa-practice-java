Problem: [Boolean Parenthesization](https://www.geeksforgeeks.org/problems/boolean-parenthesization5610/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Pair {
    int first;
    int second;
    
    public Pair(int u, int v) {
        first = u;
        second = v;
    }
}

// User function Template for Java
class Solution {
    
    static Pair recSolution(String s, Pair [][] tab, int l, int r) {
        if(l == r && s.charAt(l) == 'T') {
            return new Pair(1, 0);
        } else if(l == r && s.charAt(l) == 'F') {
            return new Pair(0, 1);
        } else if(tab[l][r] != null)
            return tab[l][r];
        
        int t = 0, f = 0;
        for(int k=l;k<r;k+=2) {
            Pair p1 = recSolution(s, tab, l, k);
            Pair p2 = recSolution(s, tab, k+2, r);
            
            if(s.charAt(k+1) == '&') {
                t += p1.first * p2.first;

                f += p1.first * p2.second;
                f += p1.second * p2.first;
                f += p1.second * p2.second;
            } else if(s.charAt(k+1) == '|') {
                t += p1.first * p2.first;
                t += p1.first * p2.second;
                t += p1.second * p2.first;
                
                f += p1.second * p2.second;
            } else if(s.charAt(k+1) == '^') {
                t += p1.first * p2.second;
                t += p1.second * p2.first;
                f += p1.first * p2.first;
                f += p1.second * p2.second;
            }
        }
        
        return tab[l][r] = new Pair(t, f);
    }
    
    static int countWays(String s) {
        // code here
        Pair [][] tab = new Pair[s.length()][s.length()];
        
        return recSolution(s, tab, 0, s.length() - 1).first;
    }
}
```