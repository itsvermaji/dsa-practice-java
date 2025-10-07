package org.example.util.algos.graphs;

import org.example.util.ds.Pair;

import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class DijkstrasAlgorithm implements ShortestPath {

    /**
     * If graph is undirected, we can use BFS solution as well.
     */
    public int [] dijkstraUnweightedGrpah(List<List<Integer>> graph, int src) {
        int n = graph.size();
        int [] dist = new int[n];
        for(int i=0;i<n;i++) dist[i] = Integer.MAX_VALUE;
        Queue<Pair> queue = new PriorityQueue<>();
        queue.add(new Pair(0, src));

        while(!queue.isEmpty()) {
            Pair node = queue.poll();
            int totDist = node.left, u = node.right;

            dist[u] = Math.min(dist[u], totDist);

            for(int v: graph.get(u)) {
                if(dist[v] == Integer.MAX_VALUE)
                    queue.add(new Pair(totDist + 1, v));
            }
        }

        for(int i=0;i<n;i++)
            if(dist[i] == Integer.MAX_VALUE) dist[i] = -1;

        return dist;
    }
}
