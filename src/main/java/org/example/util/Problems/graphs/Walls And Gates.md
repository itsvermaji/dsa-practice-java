Problem: [Walls And Gates](https://www.naukri.com/code360/problems/walls-and-gates_1092887?leftPanelTabValue=SUBMISSION)

```java
import java.util.* ;
import java.io.*; 

class Pair {
    int u;
    int v;

    public Pair(int k, int j) {
        u = k;
        v = j;
    }
}

public class Solution {
    // int inf = Integer.MAX_VALUE;
    static int inf = 2147483647;

    static int m; 
    static int n;

    public static boolean isValid(int a, int b) {
        return a >= 0 && b >= 0 && a < m && b < n;
    }

    public static int[][] bfsSolution(int [][] a) {   // m rows, n columns
        // int [][] dist = new int[m][n];

        Queue<Pair> que = new LinkedList<>();
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(a[i][j] == 0) {  // a gate
                    que.add(new Pair(i, j));
                    // dist[i][j] = 0;
                }
            }
        }


        while(!que.isEmpty()) {
            Pair tmp = que.poll();

            int [] rows = {-1, 0, 1, 0};
            int [] cols = {0, 1, 0, -1};

            for(int k=0;k<4;k++) {
                int x = rows[k] + tmp.u;
                int y = cols[k] + tmp.v;

                if(isValid(x, y) && a[x][y] == inf) {   // valid and unvisited
                    a[x][y] = 1 + a[tmp.u][tmp.v];
                    que.add(new Pair(x, y));
                }
            }
        }

        return a;
    }

    public static int[][] wallsAndGates(int[][] a, int j, int k) {
        // Write you code here
        m = j;
        n = k;
        return bfsSolution(a);
    }
}
```