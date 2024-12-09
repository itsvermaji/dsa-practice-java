package org.example.util.algos.graphs;

import org.example.Solution;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Graphs extends Solution {
    public Graphs(Scanner sc) {
        super(sc);
        this.sc = sc;

    }

    @Override
    public void solve() {




    }

    public void unweightedGraphInput() {
        int V = sc.nextInt(), E = sc.nextInt();

        List<List<Integer>> graph = new ArrayList<>(V);
        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        for (int i = 0; i < E; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            graph.get(u).add(v);
        }
    }

    public void weightedGraphInput() {
        int V = sc.nextInt(), E = sc.nextInt();

        List<List<int[]>> graph = new ArrayList<>(V);
        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        for (int i = 0; i < E; i++) {
            int u = sc.nextInt(), v = sc.nextInt(), wt = sc.nextInt();
            graph.get(u).add(new int[]{v, wt});
        }
    }
}