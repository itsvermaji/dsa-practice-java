Problem: [Negative weight cycle](https://www.geeksforgeeks.org/problems/negative-weight-cycle3504/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution
{
    private int inf = (int) 1e6;
    
    public int bellmanFord(int [][] edges, int n) {
        // it is assuming that the graph is connected, otherwise this would get fail
        int [] dist = new int[n];
        Arrays.fill(dist, inf);
        dist[0] = 0;
        
        for(int i=0;i<n-1;i++) {// relax edges in each turn
            for(var ed: edges) {
                int u = ed[0], v = ed[1], wt = ed[2];
                if(dist[u] + wt < dist[v]) {    // relax the edge
                    dist[v] = dist[u] + wt;
                }
            }
        }
        
        // if for the vth time, edge gets relaxed
        // its negative cycle
        for(var ed: edges) {
            int u = ed[0], v = ed[1], wt = ed[2];
            if(dist[u] + wt < dist[v]) return 1;
        }
        
        return 0;
    }
    
    public int isNegativeWeightCycle(int n, int[][] edges)
    {
        //code here
        return bellmanFord(edges, n);
    }
}
```