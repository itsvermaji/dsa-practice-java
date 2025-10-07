Problem: [Allocate Minimum Pages](https://www.geeksforgeeks.org/problems/allocate-minimum-number-of-pages0937/1)

```java
class Solution {
    
    public int totalStudents(int [] arr, int pages) {
        int studentCount = 1;
        int sofar = 0;

        for(int idx = 0; idx < arr.length; idx++) {
            if(sofar + arr[idx] <= pages) {
                sofar += arr[idx];
            } else {
                studentCount++;
                sofar = arr[idx];
            }
        }
        
        return studentCount;
    }
    
    public int findPages(int[] arr, int k) {
        if(k > arr.length)
            return -1;

        // code here
        // find some solution between less and more
        /*
        for each page. 
        less students, 
        
        more than k students.
        first time where it takes >= k students.
        
        increase page count when >=k, if == its the ans.
        decrease the page count when ans < k, 
        
        */
        int left = Arrays.stream(arr).max().getAsInt(), right = Arrays.stream(arr).sum();
        int ans = -1;
        while(left <= right) {
            int pg = (right + left)/2;
            int students = totalStudents(arr, pg);
            
            if(students > k) {
                left = pg + 1;
            } else {
                ans = pg;
                right = pg - 1;
            }
        }

        return ans;
    }
}
```