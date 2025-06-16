Problem: [N meetings in one room](https://www.geeksforgeeks.org/problems/n-meetings-in-one-room-1587115620/1)

```java
class Pair {
    int left;
    int right;
    
    
    public Pair(int u, int v) {
        left = u; right = v;
    }
    
    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Pair))
            return false;
        Pair obj2 = (Pair) obj;
        
        return obj2.left == left && obj2.right == right;
    }
    
    
    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }
}


class Solution {
    // Function to find the maximum number of meetings that can
    // be performed in a meeting room.
    public int maxMeetings(int start[], int end[]) {
        // add your code here
        
        int n = start.length;
        Pair [] jobs = new Pair[n];
        for(int i=0;i<n;i++) {
            jobs[i] = new Pair(start[i], end[i]);
        }
        
        
        Comparator<Pair> jobsCompr = Comparator.comparingInt(v -> v.right);
        
        Arrays.sort(jobs, jobsCompr);
        
        int count = 0, endTime = -1;
        for(int i=0;i<n;i++) {
            if(endTime < jobs[i].left) {
                endTime = jobs[i].right;
                count++;
            }
        }
        
        
        return count;
    }
}