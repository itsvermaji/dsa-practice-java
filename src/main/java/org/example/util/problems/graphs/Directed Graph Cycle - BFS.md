Problem: [Directed Graph Cycle](https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1)

## Improvements
* outedges can be removed
* No need to maintain visited array.

```java
import java.util.stream.*;

class Solution {
    
    public boolean bfsApproach(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int [] inedges = new int[n];
        int [] outedges = new int[n];
        
        for(int u=0;u<n;u++) {
            for(int v: adj.get(u)) {
                outedges[u]++;
                inedges[v]++;
            }
        }
        
        List<Integer> sources = IntStream.range(0, n)
            .filter(i -> inedges[i] == 0)
            .boxed()
            .toList();
            
        boolean [] visited = new boolean[n];
        sources.stream()
            .forEach(idx -> visited[idx] = true);
        
        Queue<Integer> queue = new ArrayDeque<>(sources);
        int processedNodes = sources.size();
        while(!queue.isEmpty()) {
            int u = queue.poll();
            
            for(int v: adj.get(u)) {
                if(visited[v])
                    continue;
                
                inedges[v]--;
                
                if(inedges[v] == 0) {
                    queue.add(v);
                    visited[v] = true;
                    processedNodes++;
                }
                    
            }
            
        }
        
        return processedNodes != n;
    }
    
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        // code here
        
        return bfsApproach(adj);
    }
}
```