package org.example.util.algos.graphs;

import java.util.List;

/**
 * Union by Rank implementation
 * Space O(n), Time: O(logn)
 */
public interface MinimumSpanningTree {

    int spanningTree(int V, int E, List<List<int[]>> adj);

}
