Problem: [Boolean Parenthesization](https://www.geeksforgeeks.org/problems/boolean-parenthesization5610/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

### Attempt: Bottom UP solution
```java
// User function Template for Java
class Solution {
        
    // public static int recursive(String s, int l, int r, boolean isTrue) {
    //     /* 0 1 2 3 4 5
    //      * T F T F T F
    //      * 
    //         break at 3, 0..2, 3..5
    //         if &, make both of them return true
    //         if |, then make eirht er of them return true
    //         if ^, make them return (true, false) OR (false, true)
    //      * 
    //      **/
         
    //     if(l == r && isTrue) return s.charAt(l) == 'T' ? 1 : 0;
    //     else if(l == r && !isTrue) return s.charAt(l) == 'F' ? 1 : 0;
        
    //     int maxTotalWays = 0;
    //     for(int div=l; div < r; div++) {// l..div, div+1..r
    //         int ff = recursive(s, l, div, false) * recursive(s, div+1, r, false);
    //         int ft = recursive(s, l, div, false) * recursive(s, div+1, r, true);
    //         int tf = recursive(s, l, div, true) * recursive(s, div+1, r, false);
    //         int tt = recursive(s, l, div, true) * recursive(s, div+1, r, true);
            
    //         int totalWays = 0;
    //         if(isTrue) {
    //             totalWays += tt;   // for AND
    //             totalWays += ft + tf + tt;     // for OR
    //             totalWays += tf + ft;     // for XOR
    //         } else {
    //             totalWays += ft + tf + ff;  // for AND
    //             totalWays += ff;  // for OR
    //             totalWays += tt + ff; // forXOR
    //         }
            
    //         maxTotalWays = Math.max(maxTotalWays, totalWays);
    //     }
        
    //     return maxTotalWays;
    // }
    
    public static int recursive(String s, int l, int r, boolean isTrue) {
        /* 0 1 2 3 4 5
         * T F T F T F
         * 
            break at 3, 0..2, 3..5
            if &, make both of them return true
            if |, then make eirht er of them return true
            if ^, make them return (true, false) OR (false, true)
         * 
         **/
        if(l == r && isTrue) return s.charAt(l) == 'T' ? 1 : 0;
        else if(l == r && !isTrue) return s.charAt(l) == 'F' ? 1 : 0;
        
        int totalWays = 0;
        for(int div = l + 1; div < r; div+=2) {
            char op = s.charAt(div);
            int ff = recursive(s, l, div-1, false) * recursive(s, div+1, r, false);
            int ft = recursive(s, l, div-1, false) * recursive(s, div+1, r, true);
            int tf = recursive(s, l, div-1, true) * recursive(s, div+1, r, false);
            int tt = recursive(s, l, div-1, true) * recursive(s, div+1, r, true);
            
            if(op == '&') {
                totalWays += (isTrue ? (tt) : (tf + ft + ff));
            } else if(op == '|') {
                totalWays += (isTrue ? tf + ft + tt : ff);
            } else {    // xor
                totalWays += (isTrue ? ft + tf : ff + tt);
            }
        }

        return totalWays;
    }
    
    public static int dpSol(String s) {
        int n = s.length();
        int [][][] tab = new int[n][n][2];
        
        for(int i=0;i<n;i+=2) {
            tab[i][i][0] = (s.charAt(i) == 'F' ? 1 : 0);
            tab[i][i][1] = (s.charAt(i) == 'T' ? 1 : 0);
        }
        
        for(int len=2;len < n; len+=2) {
            for(int start=0; start < n - len; start+=2) {
                int end = start + len;
                int falseWays = 0, trueWays = 0;
                
                for(int div = start + 1; div < end; div+=2) {
                    char op = s.charAt(div);

                    // for false
                    int ff = tab[start][div-1][0] * tab[div+1][end][0];
                    int ft = tab[start][div-1][0] * tab[div+1][end][1];
                    int tf = tab[start][div-1][1] * tab[div+1][end][0];
                    int tt = tab[start][div-1][1] * tab[div+1][end][1];
                    
                    // for true
                    if(op == '&') {
                        falseWays += tf + ft + ff;
                        trueWays += tt;
                    } else if(op == '|') {
                        falseWays += ff;
                        trueWays += tf + ft + tt;
                    } else {    // xor
                        trueWays += ft + tf;
                        falseWays += ff + tt;
                    }
                }
                
                
                tab[start][end][0] = falseWays;
                tab[start][end][1] = trueWays;
            }
        }
        
        return tab[0][n-1][1];  // true
    }
    
    static int countWays(String s) {
        // code here
        // return recursive(s, 0, s.length()-1, true);
        return dpSol(s);
    }
}
```

### Attempt: top down solution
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