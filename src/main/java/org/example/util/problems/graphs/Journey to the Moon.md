Problem: [Journey to the Moon](https://www.hackerrank.com/challenges/journey-to-the-moon/problem)

```java
class Result {

    /*
     * Complete the 'journeyToMoon' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY astronaut
     */
     
    public static int dfsUtil(List<List<Integer>> adj, boolean [] visited, int u) {
        visited[u] = true;
        int ans = 1;
        
        for(var v: adj.get(u)) {
            if(!visited[v])
                ans += dfsUtil(adj, visited, v);
        }
        
        return ans;
    }

    public static long journeyToMoon(int n, List<List<Integer>> astronaut) {
    // Write your code here
    
        // create a graph
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        

        // combine the nodes first
        for(var edge: astronaut) {
            int u = edge.get(0), v = edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        // find the no. of vertices lying in a component
        boolean [] visited = new boolean[n];
        List<Integer> counts = new ArrayList<>();
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                counts.add(dfsUtil(adj, visited, i));
            }
        }
        
        long ans = 0;
        int remaining = n;
        for(int i=0;i<counts.size();i++) {
            remaining -= counts.get(i);
            ans += counts.get(i) * remaining;
        }

        return ans;
    }

} 
```