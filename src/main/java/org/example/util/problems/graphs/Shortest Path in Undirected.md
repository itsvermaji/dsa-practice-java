Problem: [Shortest Path in Undirected](https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph-having-unit-distance/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card#)

```java
class Pair implements Comparable<Pair> {
    int first;
    int second;
    
    public Pair(int f, int s) {
        first = f;
        second = s;
    }
    
    @Override
    public int compareTo(Pair pair2) {
        return first - pair2.first;
    }
    
}

class Solution {
    private int inf = (int) 1e6;
    
    // Function to find the shortest path from a source node to all other nodes
    public int[] shortestPath(ArrayList<ArrayList<Integer>> adj, int src) {
        // code here
        int n = adj.size();
        int [] distances = new int[n];
        boolean [] visited = new boolean[n];
        Arrays.fill(distances, inf);
        Arrays.fill(visited, false);
        
        
        Queue<Pair> queue = new PriorityQueue<>();
        queue.add(new Pair(0, src));
        distances[src] = 0;
        
        while(!queue.isEmpty()) {
            var pr = queue.poll();
            
            int u = pr.second, dist = pr.first;
            if(visited[u]) continue;
            
            for(var v: adj.get(u)) {
                if(1 + dist < distances[v]) {
                    distances[v] = 1 + dist;
                    queue.add(new Pair(distances[v], v));
                }
            }
            visited[pr.second] = true;
        }
        
        for(int i=0;i<n;i++) 
            if(distances[i] == inf) distances[i] = -1;
        
        return distances;
    }
}