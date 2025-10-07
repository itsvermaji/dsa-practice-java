package org.example.util.algos.graphs;

import org.example.util.ds.Pair;
import org.example.util.ds.Tuple;

import java.util.*;

/**
 * Prim's algorithm implementation of minimum Spanning tree
 */
public class PrimsAlgorithm implements MinimumSpanningTree {

    @Override
    public int spanningTree(int V, int E, List<List<int[]>> adj) {
        // Code Here.

        int ans = 0;
        Queue<Tuple> queue = new PriorityQueue<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(new Tuple(0, 0, 0));

        List<Pair> spTree = new ArrayList<>();

        while (V - 1 > 0) {
            var node = queue.poll();
            int dist = node.a, u = node.b, par = node.c;

            if (visited.contains(u)) {
                continue;
            }

            for (var edges : adj.get(u)) {
                if (!visited.contains(edges[0])) {
                    queue.add(new Tuple(edges[1], edges[0], u));
                }
            }

            visited.add(u);
            if (u == 0) continue;
            spTree.add(new Pair(par, u));
            ans += dist;
            V--;
        }

        return ans;
    }

}
