Problem: [Minimum Platforms](https://www.geeksforgeeks.org/problems/minimum-platforms-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Pair {
    int time;
    boolean arrival;
    Pair(int u, boolean v) {
        time = u;
        arrival = v;
    }
}

class Solution {
    // Function to find the minimum number of platforms required at the
    // railway station such that no train waits.
    static int findPlatform(int arr[], int dep[]) {
        // add your code here
        int n = arr.length;
        Comparator<Pair> compr = (Pair p1, Pair p2) -> p1.time - p2.time;
        Pair [] timings =  new Pair[2 * n];
        
        for(int i=0;i<n;i++) {
            timings[i] = new Pair(arr[i], true);
            timings[n + i] = new Pair(dep[i], false);
        }
        
        Arrays.sort(timings, compr);
        
        int max = 0;
        int cnt = 0;
        for(int i=0;i<2*n;i++) {
            if(timings[i].arrival)
                cnt++;
            else 
                cnt --;
                
            max = Math.max(max, cnt);
        }
            
        return max;
    }
}
