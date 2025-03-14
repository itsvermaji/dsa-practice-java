Problem: [Path of greater than equal to k length](https://www.geeksforgeeks.org/problems/path-of-greater-than-equal-to-k-length1034/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution{
    
    boolean backtracking(List<List<Pair>> adj, boolean [] visited, int V, int K, int u, int dist) {
        if(dist >= K) return true;

        visited[u] = true;
        
        boolean ans = false;
        for(Pair v: adj.get(u)) {
            if(visited[v.first]) continue;
            ans |= backtracking(adj, visited, V, K, v.first, dist + v.second);
        }
        
        visited[u] = false;
        
        return ans;
    }
    
    boolean pathMoreThanK(int V , int E , int K , int [] A){
        // Code Here
        
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0;i<V;i++)
            adj.add(new ArrayList<>());
            
            
        int z = 0;
        while(z < A.length - 1) {
            int u = A[z++];
            int v = A[z++];
            int wt = A[z++];
            
            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt));
        }
        
        boolean [] visited = new boolean[V];
        return backtracking(adj, visited, V, K, 0, 0);
    }
    
}
```