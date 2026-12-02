Problem: [Count Strongly Connected Components](https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1#)

### Switch: 2

```java
class Solution {

    public void dfsPhase1(List<List<Integer>> adj, Deque<Integer> stk, boolean[] visited, int node) {
        visited[node] = true;
        for (int v : adj.get(node)) {
            if (visited[v])
                continue;

            dfsPhase1(adj, stk, visited, v);
        }

        stk.push(node);
    }

    public void dfsPhase2(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int node) {
        visited[node] = true;

        for (int v : adj.get(node)) {
            if (visited[v])
                continue;

            dfsPhase2(adj, visited, v);
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        List<List<Integer>> reverseAdj = new ArrayList<>();
        for(int i=0;i<n;i++)
            reverseAdj.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int v : adj.get(i)) {
                reverseAdj.get(v).add(i);
            }
        }

        Deque<Integer> stk = new ArrayDeque<>();
        boolean[] visited = new boolean[n];

        for(int i=0;i<n;i++) {
            if(!visited[i])
                dfsPhase1(reverseAdj, stk, visited, i);
        }


        int comps = 0;
        List<Integer> lis = new ArrayList<>();
        Arrays.fill(visited, false);
        while (!stk.isEmpty()) {
            int u = stk.pop();
            if (visited[u])
                continue;

            dfsPhase2(adj, visited, u);
            comps++;

        }

        return comps;
    }
}
```