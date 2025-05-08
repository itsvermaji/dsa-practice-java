Problem: [Rat in a Maze Problem - I](https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1)


```java
/*   Solved using Backtracking    */
class Solution {
    // Function to find all possible paths
    Set<String> ways = new TreeSet<>();
    
    boolean isValid(int n, int r, int c) {
        return r >= 0 && c >= 0 && r < n && c < n;
    }
    
    String getLetter(int i) {
        switch(i) {
            case 0:
                return "U";
            case 1:
                return "R";
            case 2:
                return "D";
            case 3:
                return "L";
        }

        return "K";
    }
    
    public void recSolution(int [][] maze, List<String> path, int n, int r, int c) {
        if(r == n-1 && c == n-1) {
            String way = String.join("", path);
            ways.add(way);
            return;
        }
        
        maze[r][c] = 0; // marking as visited
        
        int [] rows = {-1, 0, 1, 0};    // U, R, D, L
        int [] cols = {0, 1, 0, -1};
        for(int i=0;i<4;i++) {
            int a = r + rows[i];
            int b = c + cols[i];
            
            if(!isValid(n, a, b) || maze[a][b] == 0) continue;
            
            String ch = getLetter(i);
            path.add(ch);
            recSolution(maze, path, n, a, b);
            path.remove(path.size() - 1);
        }
        
        maze[r][c] = 1; // unmarking
    }
    
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n = maze.length;
        if(maze[0][0] == 0 || maze[n-1][n-1] == 0) return new ArrayList<>();
        
        List<String> path = new ArrayList<>();
        recSolution(maze, path, n, 0, 0);
        
        // System.out.println(ways);
        
        return new ArrayList<>(ways);
    }
}
```


Solved using dfs approach
```java
class Solution {
    // Function to find all possible paths
    ArrayList<String> paths;
    
    
    private boolean isValid(int n, int a, int b) {
        return a >= 0 && b >= 0 && a < n && b < n;
    }
    
    private String getDirection(int idx) {
        String res = "";
        switch(idx) {
            case 0:
                res = "U";
                break;
            case 1:
                res = "R";
                break;
            case 2:
                res = "D";
                break;
            case 3:
                res = "L";
                break;
        }
        return res;
    }
    
    public void dfsApproach(ArrayList<ArrayList<Integer>> mat, boolean [][] visited, String path, int n, int x, int y) {
        if(x == n-1 && y == n-1) {
            paths.add(path);
            return;
        }

        visited[x][y] = true;

        int [] rows = {-1, 0, 1, 0};
        int [] cols = {0, 1, 0, -1};

        for(int i=0;i<4;i++) {
            int a = x + rows[i];
            int b = y + cols[i];

            if(isValid(n, a, b) && mat.get(a).get(b) == 1 && !visited[a][b]) {    // valid path
                // create new visited array
                boolean [][] tmp = new boolean[n][n];
                for(int k=0;k<n;k++)
                    for(int j=0;j<n;j++)
                        tmp[k][j] = visited[k][j];

                StringBuilder newPath = new StringBuilder(path);
                newPath.append(getDirection(i));
                dfsApproach(mat, tmp, newPath.toString(), n, a, b);
            }
        }
    }
    
    
    public ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
        // code here
        int n = mat.size();
        paths = new ArrayList<>();
        boolean [][] visited = new boolean[n][n];
        
        dfsApproach(mat, visited, "", n, 0, 0);
        ArrayList<String> result = new ArrayList<>();
        
        Collections.sort(paths);
        
        return paths;
    }
}