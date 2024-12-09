package org.example.util.algos.graphs;

import java.util.Arrays;
import java.util.Scanner;

public class BellmanFord implements ShortestPath {

    public void setup() {
        Scanner sc = new Scanner(System.in);
        int V = sc.nextInt();
        int E = sc.nextInt();
        int src = sc.nextInt();
        int [][] edges = new int[E][3];
        for(int i=0;i<V;i++) {
            edges[i] = new int[]{sc.nextInt(), sc.nextInt(), sc.nextInt()};
        }
    }

    static int[] bellmanFord(int V, int[][] edges, int src) {
        // Write your code here
        int [] distance = new int[V];
        Arrays.fill(distance, (int) 1e8);
        distance[src] = 0;

        for(int i=0;i<V;i++) {
            for(int j=0;j<edges.length;j++) {
                int u = edges[j][0], v = edges[j][1], dist = edges[j][2];

                if(distance[u] != (int) 1e8 && distance[u] + dist < distance[v]) {
                    distance[v] = distance[u] + dist;
                    if(i == V - 1) return new int[] {-1};
                }
            }
        }

        return distance;
    }
}
