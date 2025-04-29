Problem: [Graph Valid Tree](https://www.naukri.com/code360/problems/graph-valid-tree_1376618?leftPanelTabValue=SUBMISSION)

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