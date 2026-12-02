Problem: [Directed Graph Cycle](https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1)

```java
class Solution {
    
    public boolean dfsUtil(ArrayList<ArrayList<Integer>> adj, int [] visited, int u) {
        if(visited[u] == 2)
            return false;
        if(visited[u] == 1) return true;
        
        visited[u] = 1;
        boolean isCyclic = false;
        for(int v: adj.get(u)) {
            isCyclic |= dfsUtil(adj, visited, v);
        }
        visited[u] = 2;
        
        return isCyclic;
    }
    
    public boolean dfsApproach(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();     // vertices
        int [] visited = new int[n];
        Arrays.fill(visited, 0);
        boolean isCyclic = false;
        
        for(int i=0;i<n;i++) {
            if(visited[i] == 0) // if the vertex is unvisited
                isCyclic |= dfsUtil(adj, visited, i);
        }
        
        return isCyclic;
    }
    
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        // code here
        return dfsApproach(adj);
    }
}
```