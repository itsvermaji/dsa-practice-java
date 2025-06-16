Problem: [Course Schedule](https://www.geeksforgeeks.org/problems/course-schedule/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution
{
    static int[] findOrder(int n, int m, ArrayList<ArrayList<Integer>> prerequisites) 
    {
        // add your code here
        int [] indegree = new int[n];
        Arrays.fill(indegree, 0);
        
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++) graph.add(new ArrayList<>());
        
        for(var edge: prerequisites) {
            int u = edge.get(1), v = edge.get(0);
            indegree[v]++;
            graph.get(u).add(v);
        }
        
        Queue<Integer> que = new LinkedList<>();
        // order
        for(int i=0;i<n;i++)
            if(indegree[i] == 0) que.add(i);
        
        boolean [] visited = new boolean[n];
        Arrays.fill(visited, false);
        int [] result = new int[n];
        int idx = 0;
        
        while(!que.isEmpty()) {
            int tmp = que.poll();
            visited[tmp] = true;
            result[idx++] = tmp;
            
            for(var v: graph.get(tmp)) {
                if(visited[v]) return new int [0];
                
                indegree[v]--;
                if(indegree[v] == 0)
                    que.add(v);
            }
        }
        
        int cnt = 0;
        for(int i=0;i<n;i++) 
            cnt += (visited[i] == false ? 1 : 0);
        
        return cnt > 0 ? new int[0] : result;
    }
}