Problem: [Articulation Point - I](https://www.geeksforgeeks.org/problems/articulation-point-1/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution
{

    boolean [] points;
    int time = 0;
    int [] disc;
    int [] low;

    private void APUtil(ArrayList<ArrayList<Integer>> graph, boolean [] visited, int u, int parent) {
        visited[u] = true;
        low[u] = disc[u] = ++time;

        int children = 0;
        for(Integer v: graph.get(u)) {
            if(!visited[v]) {
                APUtil(graph, visited, v, u);
                children++;
                low[u] = Math.min(low[u], low[v]);

                if(parent != -1 && disc[u] <= low[v]) points[u] = true;
            } else if(v != parent) {
                low[u] = Math.min(low[u], disc[v]);
            }

        }

        if(parent == -1 && children > 1) points[u] = true;
    }

    //Function to return Breadth First Traversal of given graph.
    public ArrayList<Integer> articulationPoints(int V,ArrayList<ArrayList<Integer>> graph)
    {
        // Code here
        boolean [] visited = new boolean[V];
        points = new boolean[V];
        disc = new int[V];
        low = new int[V];
        Arrays.fill(visited, false);

        for(int i=0;i<V;i++) {
            if(!visited[i]) {
                APUtil(graph, visited, i, -1);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<V;i++)
            if(points[i]) result.add(i);
            
        if(result.isEmpty()) result.add(-1);

        return result;
    }

}