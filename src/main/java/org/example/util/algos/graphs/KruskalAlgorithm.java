package org.example.util.algos.graphs;

import org.example.util.ds.DisjointSetImpl;
import org.example.util.ds.Tuple;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class KruskalAlgorithm implements MinimumSpanningTree {
    @Override
    public int spanningTree(int V, int E, List<List<int[]>> adj) {
        Queue<Tuple> queue = new PriorityQueue<>(Comparator.comparing(Tuple::getA));

        for (int i = 0; i < adj.size(); i++) {
            for (var edge : adj.get(i)) {
                int u = i, v = edge[0], wt = edge[1];
                queue.add(new Tuple(wt, u, v));
            }
        }

        var disjointSet = new DisjointSetImpl(V);

        int ans = 0;
        for (int i = 0; i < V - 1; ) {
            var edge = queue.poll();

            if (!disjointSet.isConnected(edge.b, edge.c)) {
                ans += edge.a;
                i++;
                disjointSet.union_(edge.b, edge.c);
            }

        }

        return ans;
    }
}
