Problem: [Minimum Spanning Tree](https://www.geeksforgeeks.org/problems/minimum-spanning-tree/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)


### Using Prim's Algorithm
```java
class Pair {
    int first;
    int second;
    
    public Pair(int a, int b) {
        first = a; second = b;
    }
}

class Tuple implements Comparable<Tuple> {
    int wt;
    int v;
    int u;
    
    public Tuple(int a, int b, int c) {
        wt = a; v = b; u = c;
    }
    
    @Override
    public int compareTo(Tuple tup) {
        return wt - tup.wt;
    }
}

class Solution {
    
    static int primsSolution(int V, int E, List<List<Pair>> adj) {
        boolean [] visited = new boolean[V];
        Arrays.fill(visited, false);
        int src = 0;    // 0 being the source node
        
        int totalDistance = 0;
        Queue<Tuple> pq = new PriorityQueue<>();
        pq.add(new Tuple(0, 0, -1));
        
        while(!pq.isEmpty()) {
            var tmp = pq.poll();
            
            int par = tmp.u, u = tmp.v, dist = tmp.wt;
            
            if(visited[u]) continue;
            
            visited[u] = true;
            totalDistance += dist;
            
            for(var edge: adj.get(u)) {
                int v = edge.first, wt = edge.second;
                
                pq.add(new Tuple(wt, v, par));
            }
        }
        
        return totalDistance;
    }
    
    
    static int spanningTree(int V, int E, List<List<int[]>> adj) {
        // Code Here.
        List<List<Pair>> graph = new ArrayList<>();
        for(int i=0;i<V;i++) graph.add(new ArrayList<>());

        for(int u = 0; u < V; u++) {
            for(var edge: adj.get(u)) {
                int v = edge[0], wt = edge[1];
                graph.get(u).add(new Pair(v, wt));
                graph.get(v).add(new Pair(v, wt));
            }
        }

        return primsSolution(V, E, graph);
    }
}