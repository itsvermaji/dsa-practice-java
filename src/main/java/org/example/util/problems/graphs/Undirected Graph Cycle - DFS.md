    Problem: [Undirected Graph Cycle](https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)
    
    ```java
    class Solution {
    
        public boolean dfsUtil(ArrayList<ArrayList<Integer>> adj, boolean [] visited, int u, int par) {
            visited[u] = true;
    
            for(int v: adj.get(u)) {
                if(v == par)
                    continue;
                if(visited[v])
                    return true;
    
                if(dfsUtil(adj, visited, v, u))
                    return true;
            }
    
            return false;
        }
    
        public boolean dfsApproach(ArrayList<ArrayList<Integer>> adj) {
            int n = adj.size();
            boolean [] visited = new boolean[n];
    
            boolean isCyclic = false;
    
            for(int idx=0;idx<n;idx++) {
                if(!visited[idx]) {
                    isCyclic |= dfsUtil(adj, visited, idx, idx);
                }
            }
    
            return isCyclic;
        }
    
        public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
            // Code here
            return dfsApproach(adj);
        }
    }
    ```