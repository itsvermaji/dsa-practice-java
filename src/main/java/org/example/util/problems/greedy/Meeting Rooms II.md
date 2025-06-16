Problem: [Meeting Rooms II](https://www.geeksforgeeks.org/problems/attend-all-meetings-ii/1#)

### Attempt
```java

class Solution {
    public int minMeetingRooms(int[] start, int[] end) {
        // code here
        
        Arrays.sort(start);
        Arrays.sort(end);
        
        int count=0;
        int ptr1 = 0, ptr2 = 0;
        int maxRooms = 0;
        
        while(ptr1 < start.length && ptr2 < end.length) {
            if(start[ptr1] < end[ptr2]) {   // new meeting  
                ptr1++;
                count++;
            } else {
                count--;
                ptr2++;
            }
                
            maxRooms = Math.max(maxRooms, count);
        }
        
        return maxRooms;
    }
}

```

### Attempt 
```java
class Pair {
    boolean start;
    int time;
    
    public Pair(boolean st, int time) {
        start = st;
        this.time = time;
    }
}

class Solution {
    
    public int sol1(int [] start, int [] end) {
        List<Pair> lis = new ArrayList<>();
        
        for(int i=0;i<end.length;i++) {
            lis.add(new Pair(false, end[i]));
        }

        for(int i=0;i<start.length;i++) {
            lis.add(new Pair(true, start[i]));
        }
        
        Collections.sort(lis, (p1, p2) -> {
            return p1.time - p2.time;
        });
        
        int count = 0, max = 0;
        for(int i=0;i<lis.size();i++) {
            if(lis.get(i).start) count++;
            else count--;
            
            max = Math.max(max, count);
        }
        
        return max;
    }
    
    public int sol2(int [] start, int [] end) {
        int [] time = new int[(int) 1e6 + 1];
        
        for(int i=0;i<start.length;i++) {
            time[start[i]]++;
            time[end[i]]--;
        }
        
        int max = 0, count = 0;
        for(int i=0;i<=1000000;i++) {
            count += time[i];
            max = Math.max(count, max);
        }
        
        return max;
    }
    
    public int minMeetingRooms(int[] start, int[] end) {
        // code here
        
        // return sol1(start, end);
        
        return sol2(start, end);
    }
}
```