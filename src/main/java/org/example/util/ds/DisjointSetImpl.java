package org.example.util.ds;

/**
 * Union by Rank implementation
 * Space O(n), Time: O(logn)
 */
public class DisjointSetImpl implements DisjointSet {
    public int[] par;
    public int[] rank;

    public DisjointSetImpl(int n) {
        par = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            par[i] = i;
            rank[i] = 1;
        }
    }

    @Override
    public Boolean isConnected(int a, int b) {
        // add your code here
        return findParent(a) == findParent(b);
    }

    //Function to check whether 2 nodes are connected or not.

    @Override
    public void union_(int a, int b) {
        // add your code here
        int parA = findParent(a);
        int parB = findParent(b);

        if(parA == parB) return;

        if (rank[parA] >= rank[parB]) {
            par[parB] = parA;

            if (rank[parA] == rank[parB])
                rank[parA]++;
        } else {
            par[parA] = parB;
        }
    }

    @Override
    public int findParent(int a) {
        while (a != par[a]) {
            a = par[a];
        }
        return a;
    }
}
