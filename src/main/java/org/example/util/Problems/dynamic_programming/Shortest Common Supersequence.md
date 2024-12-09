Problem: [Shortest Common Supersequence](https://www.geeksforgeeks.org/problems/shortest-common-supersequence0322/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution
{

    int recSolution(String str1, String str2, int idx1, int idx2) {
        if(idx1 == 0 || idx2 == 0) {
            return idx1 + idx2;
        }

        if(str1.charAt(idx1 - 1) == str2.charAt(idx2 - 1)) {
            return 1 + recSolution(str1, str2, idx1-1, idx2-1);
        }

        return 1 + Math.min(recSolution(str1, str2, idx1 - 1, idx2), recSolution(str1, str2, idx1, idx2 - 1));
    }

    public static int dPSpaceOptimization(String str1, String str2) {
        int m = str1.length(); int n = str2.length();

        int [] prev = new int[n + 1];
        int [] curr = new int[n + 1];

        for(int j=0;j<=n;j++) {
            prev[j] = j;
        }

        for(int i=1;i<=m;i++) {
            for(int j=0;j<=n;j++) {
                if(j == 0) {
                    curr[j] = i;
                }else if(str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    curr[j] = prev[j - 1] + 1;
                } else {
                    curr[j] = 1 + Math.min(prev[j], curr[j-1]);
                }
            }

            prev = curr.clone();
        }

        return curr[n];
    }

    public int dPSolution(String str1, String str2) {
        int m = str1.length(), n = str2.length();
        int [][]tab = new int[m+1][n+1];

        for(int i=0;i<=m;i++) {
            for(int j=0;j<=n;j++) {
                if(i == 0 || j == 0) {
                    tab[i][j] = i + j;
                }else if(str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    tab[i][j] = tab[i-1][j-1] + 1;
                } else {
                    tab[i][j] = 1 + Math.min(tab[i-1][j], tab[i][j-1]);
                }
            }
        }

        return tab[m][n];
    }

    public String dPSolutionPrinting(String str1, String str2, int m, int n) {
        int [][]tab = new int[m+1][n+1];

        for(int i=0;i<=m;i++) {
            for(int j=0;j<=n;j++) {
                if(i == 0 || j == 0) {
                    tab[i][j] = i + j;
                }else if(str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    tab[i][j] = tab[i-1][j-1] + 1;
                } else {
                    tab[i][j] = 1 + Math.min(tab[i-1][j], tab[i][j-1]);
                }
            }
        }

        // printing the supersequence
        String ans = "";
        int row = m, col = n;
        while(row >0 && col >0) {
            if(str1.charAt(row - 1) == str2.charAt(col - 1)) {
                ans += str1.charAt(row - 1);
                row--; col--;
            } else if(tab[row][col - 1] < tab[row - 1][col]) {
                ans += str2.charAt(col - 1);
                col -= 1;
            } else {
                ans += str1.charAt(row - 1);
                row -= 1;
            }
        }

        while(row > 0) {
            ans += str1.charAt(row - 1); row--;
        }
        while(col > 0) {
            ans += str2.charAt(col - 1); col--;
        }

        return new StringBuilder(ans).reverse().toString();
    }


    

    //Function to find length of shortest common supersequence of two strings.
    public static int shortestCommonSupersequence(String X,String Y,int m,int n)
    {
        //Your code here
        return dPSpaceOptimization(X, Y);
    }
}