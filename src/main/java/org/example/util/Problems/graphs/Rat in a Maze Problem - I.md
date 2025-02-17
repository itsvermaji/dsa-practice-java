Problem: [Rat in a Maze Problem - I](https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1)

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