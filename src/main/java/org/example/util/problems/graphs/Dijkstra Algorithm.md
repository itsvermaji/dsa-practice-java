Problem: [Dijkstra Algorithm](https://www.geeksforgeeks.org/problems/implementing-dijkstra-set-1-adjacency-matrix/1)

```java

class Pair {
    int first;
    int second;

    public Pair(int v, int wt) {
        first = v;
        second = wt;
    }
}

class Solution {
    private int inf = (int) 1e9;
    public int[] dijkstra(int V, int[][] edges, int src) {
        // code here
        
        List<List<Pair>> graph = new ArrayList<>();
        for(int i=0;i<V;i++) graph.add(new ArrayList<>());
        for(var k: edges) {
            graph.get(k[0]).add(new Pair(k[1], k[2]));
            graph.get(k[1]).add(new Pair(k[0], k[2]));
        }
        
        int [] dist = new int[V];
        Arrays.fill(dist, inf);
        dist[src] = 0;
        
        
        boolean [] visited = new boolean[V];
        
        PriorityQueue<Pair> queue = new PriorityQueue<>((p1, p2) -> {
            return p1.second - p2.second;
        });
        queue.add(new Pair(src, 0));
        
        while(!queue.isEmpty()) {
            var tmp = queue.poll();
            int u = tmp.first, udist = tmp.second;
            if(visited[u]) continue;

            visited[u] = true;
            
            for(var v: graph.get(u)) {
                if(!visited[v.first] && dist[u] + v.second < dist[v.first] ) {
                    queue.add(new Pair(v.first, dist[u] + v.second));
                    dist[v.first] = dist[u] + v.second;
                }
            }
            
        }
        
        return dist;
    }
}
```

