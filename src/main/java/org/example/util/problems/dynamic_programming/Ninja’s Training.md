Problem: [Ninja’s Training](https://www.naukri.com/code360/problems/ninja-s-training_3621003?source=youtube&campaign=striver_dp_videos&utm_source=youtube&utm_medium=affiliate&utm_campaign=striver_dp_videos&leftPanelTabValue=PROBLEM)

```java
public class Solution {

    public static int [] recSolution(int [][] points, int idx) {
        if(idx == -1) return new int[] {0,0,0};
        int [] prevRes = recSolution(points, idx - 1);
        int ans1 = points[idx][0] + Math.max(prevRes[1], prevRes[2]);
        int ans2 = points[idx][1] + Math.max(prevRes[0], prevRes[2]);
        int ans3 = points[idx][2] + Math.max(prevRes[0], prevRes[1]);

        return new int[] {ans1, ans2, ans3};
    }

    public static int dpSolution(int [][] points, int n) {
        int [][] tab = new int[n+1][3];
        for(int idx=1;idx<=n;idx++) {
            int [] prevRes = tab[idx - 1];
            int ans1 = points[idx-1][0] + Math.max(prevRes[1], prevRes[2]);
            int ans2 = points[idx-1][1] + Math.max(prevRes[0], prevRes[2]);
            int ans3 = points[idx-1][2] + Math.max(prevRes[0], prevRes[1]);

            tab[idx] = new int[] {ans1, ans2, ans3};
        }

        return Math.max(Math.max(tab[n][0], tab[n][1]), tab[n][2]);
    }

    // similarly space optimized also possible

    public static int ninjaTraining(int n, int points[][]) {

        // Write your code here..

        // int [] res = recSolution(points, n-1);
        // return Math.max(res[0], Math.max(res[1], res[2]));

        return dpSolution(points, n);
    }

}
```