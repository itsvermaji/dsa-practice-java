package org.example.util.algos.graphs;

import java.util.Arrays;

public class FloydWarshall implements ShortestPath {

    public void minimumDistance(int n, int[][] edges) {
        int [][] distances = new int[n][n];
        for(int i=0;i<n;i++)
            Arrays.fill(distances[i], (int) 1e8);
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                if(i ==j) distances[i][j] = 0;
            }
        }

        for(int i=0;i<edges.length;i++) {
            int u = edges[i][0], v = edges[i][1], dist = edges[i][2];
            distances[u][v] = dist;
            distances[v][u] = dist;
        }

        for(int tempCity = 0; tempCity < n; tempCity++) {
            for(int i=0;i<n;i++) {
                for(int j = 0; j < n; j++) {
                    int city1 = i, city2 = j;
                    distances[city1][city2] = Math.min(distances[city1][city2],
                            distances[city1][tempCity] + distances[tempCity][city2]);
                }
            }
        }

    }
}
