Problem: [Connected Components in an Undirected Graph](https://www.geeksforgeeks.org/problems/connected-components-in-an-undirected-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    public void dfsUtil(ArrayList<ArrayList<Integer>> list, boolean [] vis, ArrayList<Integer> res, int idx) {
        vis[idx] = true;
        res.add(idx);
        
        for(var v: list.get(idx)) {
            if(vis[v]) continue;
            
            dfsUtil(list, vis, res, v);
        }
    } 
    
    public ArrayList<ArrayList<Integer>> dfsSolution(ArrayList<ArrayList<Integer>> list) {
        int V = list.size();
        boolean [] vis = new boolean[V];
        
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for(int i=0;i<V;i++) {
            if(!vis[i]) {
                var li = new ArrayList<Integer>();
                dfsUtil(list, vis, li, i);
                res.add(li);
            }
        }
        
        for(var k: res) {
            Collections.sort(k);
        }
        
        return res;
    }
    
    public ArrayList<ArrayList<Integer>> connectedcomponents(int v, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i=0;i<v;i++) graph.add(new ArrayList<>());
        
        for(var k: edges) {
            graph.get(k[0]).add(k[1]);
            graph.get(k[1]).add(k[0]);
        }
        
        return dfsSolution(graph);
    }
}
```