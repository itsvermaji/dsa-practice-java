Problem: [Graph Valid Tree](https://www.naukri.com/code360/problems/graph-valid-tree_1376618?leftPanelTabValue=SUBMISSION)

### Attempt
class Solution {

    public void dfs(List<List<Integer>> graph, boolean [] vis, int src) {
        vis[src] = true;

        for(var v: graph.get(src)) {
            if(!vis[v])
                dfs(graph, vis, v);
        }
    }

    public boolean validTree(int n, int[][] edges) {

        // must be a single component

        // edges.

        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++) {
            graph.add(new ArrayList<>());
        }

        for(var ed: edges) {
            int u = ed[0], v = ed[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean [] vis = new boolean[n];
        int count = 0;
        for(int src = 0; src < n; src++) {
            if(!vis[src]) {
                dfs(graph, vis, src);
                count++;
            }
        }

        return count == 1 && (edges.length == (n-1));
    }
}


### Attempt 
```java
import java.util.* ;
import java.io.*; 
public class Solution {
    
    static public boolean isNonCyclic(List<List<Integer>> graph, char [] vis, int idx, int par) {
        vis[idx] = 'g';

        boolean ans = true;
        for(var v: graph.get(idx)) {
            if(v == par) continue;

            if(vis[v] == 'g') 
                return false;
            else if(vis[v] == 'w') {
                ans &= isNonCyclic(graph, vis, v, idx);
            } 
        }

        vis[idx] = 'b';
        return ans;
    }

    static public boolean dfsSolution(List<List<Integer>> graph) {
        char [] vis = new char[graph.size()];
        Arrays.fill(vis, 'w');

        boolean ans = true;
        int count = 0;
        for(int i=0;i<graph.size();i++) {
            if(vis[i] == 'w') {
                count++;
                ans &= isNonCyclic(graph, vis, i, -1);
            }
        }

        return ans && count == 1;
    }

    public static Boolean checkGraph(int[][] edges, int n, int m) {
        // Write your code here

        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++) {
            graph.add(new ArrayList<>());
        }

        for(var k: edges) {
            graph.get(k[0]).add(k[1]);
            graph.get(k[1]).add(k[0]);
        }

        return dfsSolution(graph);
    }
}
```