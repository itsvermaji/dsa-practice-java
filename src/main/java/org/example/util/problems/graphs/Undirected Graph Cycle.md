Problem: [Undirected Graph Cycle](https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)

```java
class Pair {
    int first;
    int second;
    
    public Pair(int a, int b) {
        first = a; second = b;
    }
    
    public static Pair to(int a, int b) {
        return new Pair(a, b);
    }
}


class Solution {
    
    public boolean bfsUtil(List<List<Integer>> graph, boolean [] visited, int V, int src) {
        Queue<Pair> que = new LinkedList<>();
        que.add(Pair.to(src, -1));
        
        while(!que.isEmpty()) {
            var tmp = que.poll();
            
            for(var k: graph.get(tmp.first)) {
                if(k == tmp.second) continue;
                
                if(!visited[k]) {
                    visited[k] = true;
                    que.add(Pair.to(k, tmp.first));
                } else {
                    return true;
                }
            }
            
        }
        
        return false;
    }
    
    boolean bfsApproach(List<List<Integer>> graph, int V, int src) {
        boolean [] visited = new boolean[V];
        
        for(int i=0;i<V;i++) {
            if(!visited[i]) {
                boolean ans = bfsUtil(graph, visited, V, i);
                if(ans) return true;
            }
        }
        
        return false;
    }
    
    public boolean dfsUtil(List<List<Integer>> graph, boolean [] visited, int V, int src, int par) {
        visited[src] = true;
        
        boolean ans;
        for(var k: graph.get(src)) {
            if(k == par) continue;

            if(!visited[k]) {
                ans = dfsUtil(graph, visited, V, k, src);
            } else {
                return true;
            }
            
            if(ans) return true;
        }
        
        return false;
    }
    
    public boolean dfsApproach(List<List<Integer>> graph, int V) {
        boolean [] visited = new boolean[V];
        
        for(int i=0;i<V;i++) {
            if(!visited[i]) {
                boolean ans = dfsUtil(graph, visited, V, i, -1);
                
                if(ans) return true;
            }
        }
        
        return false;
    }
    
    public boolean isCycle(int V, int[][] edges) {
        // Code here
        
        List<List<Integer>> graph = new ArrayList<>();
        
        for(int i=0;i<V;i++) graph.add(new ArrayList<>());
        
        for(var k: edges) {
            graph.get(k[0]).add(k[1]);
            graph.get(k[1]).add(k[0]);
        }
        
        
        // return bfsApproach(graph, V, 0);
        return dfsApproach(graph, V);
    }
}
```