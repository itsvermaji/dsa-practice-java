Problem: [Bipartite Graph](https://www.geeksforgeeks.org/problems/bipartite-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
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
    
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        V = adj.size();
        // System.out.println(bfsApproach(adj));
        return dfsApproach(adj);
    }
}