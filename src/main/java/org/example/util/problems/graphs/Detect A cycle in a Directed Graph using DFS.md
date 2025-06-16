Problem: [Detect A cycle in a Directed Graph using DFS](https://www.geeksforgeeks.org/detect-cycle-in-a-graph/)

```java
class Solution {
    
    public boolean dfsUtil(List<List<Integer>> graph, char [] visited, int src) {
        
        visited[src] = 'p';
        for(var v: graph.get(src)) {
            if(visited[v] == 'v') continue;
            if(visited[v] == 'u') {
                if(dfsUtil(graph, visited, v))  return true;
            } else {
                return true;
            }
        }
        
        visited[src] = 'v';
        
        return false;
    }
    
    public boolean dfsSolution(List<List<Integer>> graph, int V) {
        char [] visited = new char[V];
        Arrays.fill(visited, 'u');
        
        
        for(int i=0;i<V;i++) {
            if(visited[i] == 'u') {
                if(dfsUtil(graph, visited, i)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public boolean bfsSolution(List<List<Integer>> graph, int V) {
        int [] indegree = new int[V];
        boolean [] visited = new boolean[V];
        
        for(var lis: graph) {
            for(var v: lis)
                indegree[v]++;
        }
        
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<V;i++)
            if(indegree[i] == 0) {
                queue.add(i);
                visited[i] = true;
            }
        
        int count = 0;
        while(!queue.isEmpty()) {
            int u = queue.poll();
            count++;
            
            for(int v: graph.get(u)) {
                indegree[v]--;
                
                if(indegree[v] == 0) {
                    queue.add(v);
                    visited[v] = true;
                }
            }
        }
        
        return count != V;
    }
    
    public boolean isCyclic(int V, int[][] edges) {
        // code here
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<V;i++) graph.add(new ArrayList<>());
        for(var k: edges) {
            graph.get(k[0]).add(k[1]);
        }
        
        
        // return dfsSolution(graph, V);
        return bfsSolution(graph, V);
    }
}
```