Problem: [Strongly Connected](https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
// Function to find number of strongly connected components in the graph.
Stack<Integer> stack;

    public Solution() {
        stack = new Stack<>();
    }
    
    public void dfs(ArrayList<ArrayList<Integer>> adj, boolean [] visited, int idx) {
        visited[idx] = true;
        
        for(Integer v: adj.get(idx)) {
            if(!visited[v]) {
                dfs(adj, visited, v);
            }
        }
        
        stack.push(idx);
    }
    
    public int kosaraju(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        boolean [] visited = new boolean[n];
        Arrays.fill(visited, false);
        
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                dfs(adj, visited, i);
            }
        }
        
        // reverse the graph.
        ArrayList<ArrayList<Integer>> reverseAdj = new ArrayList<>();
        for(int i=0;i<n;i++) reverseAdj.add(new ArrayList<>());
        
        for(int u = 0; u < adj.size(); u++) {
            for(Integer v: adj.get(u)) {
                reverseAdj.get(v).add(u);
            }
        }
        
        
        int cnt = 0;
        Arrays.fill(visited, false);
        while(!stack.isEmpty()) {
            int idx = stack.pop();
            if(!visited[idx]) {
                dfs(reverseAdj, visited, idx);
                cnt++;
            }
        }
        return cnt;
    }
}