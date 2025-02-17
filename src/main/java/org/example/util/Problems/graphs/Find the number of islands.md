Problem: [Find the number of islands    ](https://www.geeksforgeeks.org/problems/find-the-number-of-islands/1)

```java
class Solution {
    int n;
    int m;
    boolean [][] visited;
    
    
    boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < m && y < n;
    }
    
    public void dfsApproach(char [][] grid, int i, int j) {
        visited[i][j] = true;
        
        for(int a = -1; a <= 1; a++) {
            for(int b = -1; b <= 1; b++) {
                int x = i + a;
                int y = j + b;
                
                if(!isValid(x, y)) continue;
                if(grid[x][y] == '0' || visited[x][y]) continue;
                
                dfsApproach(grid, x, y);
            }
        }
    }
    
    
    public int numIslands(char[][] grid) {
        // Code here
        m = grid.length;
        n = grid[0].length;
        visited = new boolean[m][n];
        for(int i=0;i<m;i++) Arrays.fill(visited[i], false);
        
        int comps = 0;
        
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(!visited[i][j] && grid[i][j] == '1') {
                    dfsApproach(grid, i, j);
                    comps++;
                }
            }
        }
        
        return comps;
    }
}