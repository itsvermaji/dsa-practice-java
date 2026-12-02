Problem: [Topological sort](https://www.geeksforgeeks.org/problems/topological-sort/1)

```java
// 2nd Switch
import java.util.stream.*;

class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        
        int n = adj.size();
        int [] inDegree = new int[n];
        for(int u=0;u < n; u++) {
            for(int v: adj.get(u)) {
                inDegree[v]++;
            }
        }
        
        List<Integer> sources = IntStream.range(0, n)
            .filter(idx -> inDegree[idx] == 0)
            .boxed()
            .toList();
            
        ArrayList<Integer> sorted = new ArrayList<>(sources);
        Queue<Integer> queue = new ArrayDeque<>(sources);

        while(!queue.isEmpty()) {
            int u = queue.remove();
            
            for(int v: adj.get(u)) {
                inDegree[v]--;
                
                if(inDegree[v] == 0) {
                    queue.add(v);
                    sorted.add(v);
                }
            }
        }
        
        return sorted;
    }
}
```