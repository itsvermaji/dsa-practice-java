Problem: [Number of Islands II](https://www.naukri.com/code360/problems/number-of-islands-ii_1266048?leftPanelTabValue=PROBLEM)

```java
import java.util.*;

class DSU {
    int [] rank;
    int [] parent;
    int M, N;
    int islands = 0;

    public DSU(int m, int n) {
        M = m;
        N = n;
        rank = new int[m * n];
        parent = new int[m * n];
        Arrays.fill(parent, -1);
    }

    public boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < M && y < N;
    }

    public int findUltParent(int n) {
        while(parent[n] != n) n = parent[n];
        return n;
    }

    public int convertTo1D(int x, int y) {
        return x * N + y;
    }

    public void makeIsland(int x, int y) {
        // put 'x'
        int num = convertTo1D(x, y);
        if(parent[num] != -1) return;	// already an island

        rank[num] = 1;	// make island
        parent[num] = num;
        islands++;

        // merge it with other islands
        int [] rows = {-1, 0, 1, 0};
        int [] cols = {0, 1, 0, -1};

        for(int i=0;i<4;i++) {
            int a = rows[i] + x;
            int b = cols[i] + y;
            islands -= merge(x, y, a, b);
        }
    }

    public int merge(int x, int y, int a, int b) {
        if(!isValid(a, b)) return 0;	// no merging

        int num1 = convertTo1D(x, y);
        int num2 = convertTo1D(a, b);
        if(parent[num1] == -1 || parent[num2] == -1) return 0; 	// not an island

        int par1 = findUltParent(num1);

        int par2 = findUltParent(num2);

        if( par1 == par2) return 0;	// same parent, no merging


        if(rank[par1] < rank[par2]) {	// swapped
            int tmp = num1;
            num1 = num2;
            num2 = tmp;

            tmp = par1;
            par1 = par2;
            par2 = tmp;
        }

        parent[par2] = par1;
        if(rank[par1] == rank[par2]) rank[par1]++;
        return 1;	// merge successfull
    }


    public int getIslands() {
        return islands;
    }
}

public class Solution {

    public static int[] numOfIslandsII(int n, int m, int[][] q) {

        // Write your code here.

        // water everywhere
        /*
            each x, y, turn that to land
            while putting a land islands will increase
            suppose x islands and I have boundary touching, 
            find the final island 4 -> 4 + 1 -> 

            // if shares the boundary with any other island
            // merge it
            // decrease the count

        */
        int [] ans = new int[q.length];
        var dsu = new DSU(n, m);
        for(int i=0;i<q.length;i++) {
            dsu.makeIsland(q[i][0], q[i][1]);
            ans[i] = dsu.getIslands();
        }

        return ans;
    }
}
```