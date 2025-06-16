Problem: [Cycle in a Directed Graph](https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

It has two approaches:-
>* DFS solution
>* Topological Sort (Kahn's Algorithm)

```java
class Solution {
    boolean dfsApproach(ArrayList<ArrayList<Integer>> graph, boolean [] visited, boolean [] recStack, int idx, int par) {
        boolean ans = false;
        visited[idx] = true;
        recStack[idx] = true;
        for(int v: graph.get(idx)) {
            if(!visited[v])
                ans |= dfsApproach(graph, visited, recStack, v, idx);
            else if(recStack[v])
                ans = true;

            if(ans) break;
        }

        recStack[idx] = false;
        return ans;
    }

    public boolean isCyclic(int n, ArrayList<ArrayList<Integer>> graph) {
        // Write your code here.
        boolean [] visited = new boolean[n];
        boolean [] recStack = new boolean[n];
        Arrays.fill(visited, false);
        Arrays.fill(recStack, false);

        boolean ans = false;
        for(int i=0;i<n;i++) {
            if(!visited[i])
                ans |= dfsApproach(graph, visited, recStack, i, -1);

            if(ans) break;
        }

        return ans;
    }
}