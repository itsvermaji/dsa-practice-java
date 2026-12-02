package org.example;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

record Pair(int first, int second) {

    public static Pair to(int first, int second) {
        return new Pair(first, second);
    }
}

class Solution {

    public boolean bfsApproach(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        Queue<Pair> queue = new ArrayDeque<>();
        boolean [] visited = new boolean[n];



        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                queue.add(Pair.to(i, i));
                visited[i] = true;

                while(!queue.isEmpty()) {
                    Pair pr = queue.remove();
                    int u = pr.first();
                    int par = pr.second();

                    for(int v: adj.get(u)) {
                        if(v == par)
                            continue;
                        else if(visited[v])
                            return true;

                        queue.add(Pair.to(v, u));
                        visited[v] = true;
                    }
                }

            }

        }

        return false;
    }

    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        return bfsApproach(adj);
    }
}

public class Main2 {
    public static String outputFile = "Output.txt";
    public static String inputFile = "Input.txt";
    private static Scanner sc;

    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream stream = new FileInputStream(inputFile);
        System.setIn(stream);
        sc = new Scanner(System.in);

        PrintStream o = new PrintStream(outputFile);
        System.setOut(o);






    }


}
