Problem: [Bipartite Graph](https://www.geeksforgeeks.org/problems/bipartite-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

## Switch: 2

### DFS
```java
class Solution {
    public boolean isCyclic(int[][] graph, int[] nodeStates, int u, int par) {
        int col = nodeStates[u];
        boolean cycle = false;

        for (int v : graph[u]) {
            if (nodeStates[v] == col) {
                return true;
            } else if (nodeStates[v] != 0) {    // different colour
                continue;
            }

            nodeStates[v] = 3 - col;
            cycle |= isCyclic(graph, nodeStates, v, u);
        }

        return cycle;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] nodeStates = new int[n];

        for (int i = 0; i < n; i++) {
            if (nodeStates[i] == 0) {
                nodeStates[i] = 1;
                if (isCyclic(graph, nodeStates, i, -1)) {
                    return false;
                }
            }
        }

        return true;
    }
}
```

### BFS
```java
class Solution {
    public boolean isCyclic(int[][] graph, int[] nodeStates, int[] parent, int node) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(node);
        nodeStates[node] = 1;
        parent[node] = -1;


        while (!queue.isEmpty()) {
            int u = queue.poll();
            int col = nodeStates[u];

            for (int v : graph[u]) {
                if (nodeStates[v] == col) {
                    return true;
                } else if (nodeStates[v] != 0) {    // different colour
                    continue;
                }

                nodeStates[v] = 3 - col;
                parent[v] = u;
                queue.add(v);
            }
        }

        return false;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] nodeStates = new int[n];
        int[] parent = new int[n];
        Arrays.setAll(parent, i -> -1);

        for (int i = 0; i < n; i++) {
            if (nodeStates[i] == 0) {
                if(isCyclic(graph, nodeStates, parent, i))
                    return false;
            }
        }

        System.out.println(Arrays.toString(nodeStates));

        return true;
    }
}
```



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