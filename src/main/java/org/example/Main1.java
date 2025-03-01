package org.example;

import java.io.FileNotFoundException;
import java.text.MessageFormat;
import java.util.Scanner;


//{ Driver Code Starts
import java.util.*;
import java.io.*;
import java.lang.*;

class Solution {
    int V;

    public boolean dfsUtil(ArrayList<ArrayList<Integer>> adj, char [] visited, int u, int par) {
        for(var v: adj.get(u)) {
            if(visited[v] == 'w') {
                visited[v] = visited[u] == 'r' ? 'g' : 'r';
                dfsUtil(adj, visited, v, u);    // assign opposite color
            } else if(v != par && visited[u] == visited[v]) {
                // if opposite color, return false
                return false;
            }
        }

        return true;
    }

    public boolean dfsApproach(ArrayList<ArrayList<Integer>> adj) {
        char [] visited = new char[V];
        Arrays.fill(visited, 'w');  // white color

        boolean ans = true;
        for(int i=0;i<V;i++) {
            if(visited[i] == 'w') {
                visited[i] = 'r';
                ans &= dfsUtil(adj, visited, i, -1);
            }
        }

        return ans;
    }

    public boolean bfsUtil(ArrayList<ArrayList<Integer>> adj, char [] visited, int src, int par) {

        int [] pars = new int[V];
        Queue<Integer> que = new LinkedList<>();
        que.add(src);

        while(!que.isEmpty()) {
            int u = que.poll();

            for(Integer v: adj.get(u)) {
                if(pars[v] == par) continue;

                if(visited[v] == 'w') {
                    visited[v] = (visited[u] == 'r' ? 'g' : 'r');
                    pars[v] = u;
                    que.add(v);
                } else if(visited[u] == visited[v]) {
                    System.out.println(u + " " + v);
                    System.out.println(visited[u] + " " + visited[v]);
                    return false;
                }

            }
        }

        return true;
    }

    public boolean bfsApproach(ArrayList<ArrayList<Integer>> adj) {
        char [] visited = new char[V];
        Arrays.fill(visited, 'w');

        boolean ans = true;
        for(int i=0;i<V;i++) {
            visited[i] = 'r';
            ans &= bfsUtil(adj, visited, i, -1);

        }
        return ans;
    }

    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        V = adj.size();
        System.out.println(bfsApproach(adj));
        return dfsApproach(adj);
    }
}

public class Main1 {
    public static String outputFile = "Output.txt";
    public static String inputFile = "Input.txt";
    private static Scanner sc;

    public static void main(String[] args) throws IOException {
        FileInputStream stream = new FileInputStream(inputFile);
        System.setIn(stream);
        sc = new Scanner(System.in);

//
        PrintStream o = new PrintStream(outputFile);
        System.setOut(o);

        int t = sc.nextInt();
        while(t-- > 0) {
            int V = sc.nextInt();
            int E = sc.nextInt();

            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for(int i=0;i<V;i++) adj.add(new ArrayList<>());

            for(int i=0;i<E;i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            System.out.println(new Solution().isBipartite(adj));
        }

    }

}
