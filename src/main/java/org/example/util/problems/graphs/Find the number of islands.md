Problem: [Find the number of islands    ](https://www.geeksforgeeks.org/problems/find-the-number-of-islands/1)

### Switch 2
```java
class Solution {

    public void bfsUtil(char [][] grid, boolean[][] visited, int r, int c) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{r, c});
        visited[r][c] = true;

        int [] rows = new int[]{-1, 0, 1, 0};
        int [] cols = new int[]{0, 1, 0, -1};
        while(!queue.isEmpty()) {
            int r1 = queue.peek()[0];
            int c1 = queue.remove()[1];

            for(int idx=0;idx < 4;idx++) {
                int a = r1 + rows[idx];
                int b = c1 + cols[idx];

                if((a >= 0 && b >= 0 && a < m && b < n) &&
                        grid[a][b] == '1' &&
                        !visited[a][b]
                ) {
                    queue.add(new int[]{a, b});
                    visited[a][b] = true;
                }
            }
        }
    }

    public int bfsApproach(char [][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean [][] visited = new boolean[m][n];

        int count = 0;
        for(int r=0;r<m; r++) {
            for(int c=0;c < n;c++) {
                if(grid[r][c] == '1' && !visited[r][c]) {
                    count++;
                    bfsUtil(grid, visited, r, c);
                }
            }
        }

        return count;
    }

    public int numIslands(char[][] grid) {
        return bfsApproach(grid);
    }
}
```

### Attempt 2
```java
class Solution {

    public boolean isValid(int r, int c, int m, int n) {
        return r >= 0 && c >= 0 && r < m && c < n;
    }

    public int bfsUtil(char [][] grid, int m, int n, int r, int c) {
        Queue<int [] > que = new LinkedList<>();
        que.add(new int[]{r, c});
        grid[r][c] = '0';


        while(!que.isEmpty()) {
            int [] src = que.poll();
        
            int [] rows = {-1, 0, 1, 0};
            int [] cols = {0, 1, 0, -1};

            for(int i=0;i<4;i++) {
                int a = src[0] + rows[i];
                int b = src[1] + cols[i];

                if(isValid(a, b, m, n) && grid[a][b] == '1') {
                    grid[a][b] = '0';
                    que.add(new int[]{a, b});
                }
            }
        
        }

        return 0;
    }

    public int bfsSolution(char [][] grid, int m, int n) {
        boolean [][] visited = new boolean[m][n];
        int count = 0;

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(grid[i][j] == '1') {
                    count++;
                    bfsUtil(grid, m, n, i, j);
                }
            }
        }

        return count;
    }

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        return bfsSolution(grid, m, n);
    }
}
```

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