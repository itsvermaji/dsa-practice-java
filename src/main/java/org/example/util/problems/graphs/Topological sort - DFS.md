Problem: [Topological sort](https://www.geeksforgeeks.org/problems/topological-sort/1)

### Second Switch

### Follow-ups
>* Fix the bug and send me the changed lines.
>* After your fix, an early return leaves some nodes in state 1. Why is that safe here?
>* Why does pushing a node before exploring its neighbours fail? Try 0→1, 0→2, 2→1.
>* Can DFS and Kahn's algorithm return different orders for the same graph? Can both be correct?
>* How would you check whether a graph has exactly one topological order?
>* After the early return, nodes 0, 1 and 2 are still in state 1. Why is that safe here? When could it cause a bug if you reused the same visited array?
>* How would you change this to return the nodes in the cycle? For the graph above, you should get only 1 and 2.
>* On a chain of 100,000 nodes, recursion may overflow. With an explicit stack, how will you know when all of a node's neighbours are finished, so you can mark it 2?

```java
class Solution {


    public boolean dfsUtil(ArrayList<ArrayList<Integer>> adj, int [] visited, Deque<Integer> stk, int u) {
        visited[u] = 1;

        for(int v: adj.get(u)) {
            if(visited[v] == 2)
                continue;
            if(visited[v] == 1)
                return true;

            if(dfsUtil(adj, visited, stk, v))
                return true;
        }

        visited[u] = 2;
        stk.push(u);
        return false;
    }

    public ArrayList<Integer> dfsSolution(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        Deque<Integer> stk = new ArrayDeque<>();
        int [] visited = new int[n];

        for(int idx = 0; idx < n; idx++) {
            if(visited[idx] == 0) {
                if(dfsUtil(adj, visited, stk, idx)) {
                    return new ArrayList<>();
                }
            }
        }

        // use stack
        ArrayList<Integer> result = new ArrayList<>();
        while(!stk.isEmpty()) {
            result.add(stk.pop());
        }
        return result;
    }

    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here

        return dfsSolution(adj);

    }
}
```
### First Switch

```java
class Solution {
    
    private static iner  [] indegree;
    private static boolean [] visited;
    
    
    public static void dfs(ArrayList<ArrayList<Integer>> adj, int node, int par) {
        visited[node] = true;
        
        for(var v: adj.get(node)) {
            if(v == par) continue;
            
            indegree[v]++;
            if(!visited[v]) {
                dfs(adj, v, node);
            }
        }
        
    }
    
    // Function to return list containing vertices in Topological order.
    static ArrayList<Integer> topologicalSort(ArrayList<ArrayList<Integer>> adj) {
        // Your code here
        int nodes = adj.size();
        Queue<Integer> que = new LinkedList<>();
        visited = new boolean[nodes];
        indegree = new int[nodes];
        Arrays.fill(indegree, 0);
        
        for(int i=0; i< nodes; i++) {
            if(!visited[i]) {
                dfs(adj, i, -1);
            }
        }
        
        for(int i=0;i<nodes;i++) {
            if(indegree[i] == 0) que.add(i);
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        Arrays.fill(visited, false);
        
        while(!que.isEmpty()) {
            var tmp = que.poll();
            result.add(tmp);
            visited[tmp] = true;
            
            for(var v: adj.get(tmp)) {
                if(!visited[v]) {
                    indegree[v]--;
                }
                
                if(indegree[v] == 0) que.add(v);
            }
        }
        
        return result;
    }
}
```