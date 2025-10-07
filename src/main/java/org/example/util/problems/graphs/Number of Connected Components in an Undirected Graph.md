Problem: [Number of Connected Components in an Undirected Graph](https://neetcode.io/problems/count-connected-components)

```java
class Solution {

    public void dfs(List<List<Integer>> graph, boolean [] vis, int src) {
        vis[src] = true;

        for(var v: graph.get(src)) {
            if(!vis[v]) dfs(graph, vis, v);
        }
    }

    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++) graph.add(new ArrayList<>());

        for(var ed: edges) {
            int u = ed[0], v = ed[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean [] vis = new boolean[n];
        int count = 0;
        for(int src=0;src < n; src++) {
            if(!vis[src]) {
                count++;
                dfs(graph, vis, src);
            }
        }

        return count;
    }
}

```