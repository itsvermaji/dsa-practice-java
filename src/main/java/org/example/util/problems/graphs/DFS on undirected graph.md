Problem: [DFS of Graph](https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1)

```java
class Solution {

    public void dfsUtil(ArrayList<ArrayList<Integer>> adj, boolean [] visited, List<Integer> ans, int u) {
        visited[u] = true;
        ans.add(u);

        for(int v: adj.get(u)) {
            if(!visited[v]) {
                dfsUtil(adj, visited, ans, v);
            }
        }
    }

    public ArrayList<Integer> dfsSolution(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();
        boolean [] visited = new boolean[n];

        dfsUtil(adj, visited, ans, 0);

        return ans;
    }

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here

        return dfsSolution(adj);
    }
}
```