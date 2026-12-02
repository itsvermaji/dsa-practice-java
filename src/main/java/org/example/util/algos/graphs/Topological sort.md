Problem: [Topological sort](https://www.geeksforgeeks.org/problems/topological-sort/1)

```java
// 2nd Switch
import java.util.stream.*;

class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        
        int n = adj.size();
        int [] inDegree = new int[n];
        for(int u=0;u < n; u++) {
            for(int v: adj.get(u)) {
                inDegree[v]++;
            }
        }
        
        List<Integer> sources = IntStream.range(0, n)
            .filter(idx -> inDegree[idx] == 0)
            .boxed()
            .toList();
            
        ArrayList<Integer> sorted = new ArrayList<>(sources);
        Queue<Integer> queue = new ArrayDeque<>(sources);

        while(!queue.isEmpty()) {
            int u = queue.remove();
            
            for(int v: adj.get(u)) {
                inDegree[v]--;
                
                if(inDegree[v] == 0) {
                    queue.add(v);
                    sorted.add(v);
                }
            }
        }
        
        return sorted;
    }
}
```

```java
class Solution {
    
    private static iner  [] indegree;
    private static boolean [] visited;
    
    
    public static void dfs(ArrayList<ArrayList<Integer>> adj, int node, int par) {
        visited[node] = true;
        
        for(var v: adj.get(node)) {
            if(v == par) continue;
            
            indegree[v]++;
            if(!visited[v]) {
                dfs(adj, v, node);
            }
        }
        
    }
    
    // Function to return list containing vertices in Topological order.
    static ArrayList<Integer> topologicalSort(ArrayList<ArrayList<Integer>> adj) {
        // Your code here
        int nodes = adj.size();
        Queue<Integer> que = new LinkedList<>();
        visited = new boolean[nodes];
        indegree = new int[nodes];
        Arrays.fill(indegree, 0);
        
        for(int i=0; i< nodes; i++) {
            if(!visited[i]) {
                dfs(adj, i, -1);
            }
        }
        
        for(int i=0;i<nodes;i++) {
            if(indegree[i] == 0) que.add(i);
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        Arrays.fill(visited, false);
        
        while(!que.isEmpty()) {
            var tmp = que.poll();
            result.add(tmp);
            visited[tmp] = true;
            
            for(var v: adj.get(tmp)) {
                if(!visited[v]) {
                    indegree[v]--;
                }
                
                if(indegree[v] == 0) que.add(v);
            }
        }
        
        return result;
    }
}