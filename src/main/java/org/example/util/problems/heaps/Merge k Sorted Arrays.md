Problem: [Merge k Sorted Arrays](https://www.geeksforgeeks.org/problems/merge-k-sorted-arrays/1)

```java
// User function Template for Java

class Solution {
    // Function to merge k sorted arrays.
    
    public static void divideAndConquer(int [][] arr, int l, int r, int k) {
        if(r - l == 0) return;
        
        int mid = l + (r - l)/2;
        
        divideAndConquer(arr, l, mid, k);
        divideAndConquer(arr, mid + 1, r, k);
        
        int size1 = (mid - l + 1) * k;
        int size2 = (r - mid) * k;
        
        int [] tmpArr = new int[size1 + size2];
        int ptr1 = 0, ptr2 = 0, ptr = 0;
        
        // sort l to mid, then mid + 1 to r
        while(ptr1 < size1 && ptr2 < size2) {
            int r1 = l + ptr1/k;
            int c1 = ptr1 % k;
            
            int r2 = mid + 1 + ptr2/k;
            int c2 = ptr2 % k;
            
            if(arr[r1][c1] <= arr[r2][c2]) {
                tmpArr[ptr] = arr[r1][c1];
                ptr1++; ptr++;
            } else {
                tmpArr[ptr] = arr[r2][c2];
                ptr++; ptr2++;
            }
        }
        
        while(ptr1 < size1) {
            int r1 = l + ptr1/k;
            int c1 = ptr1 % k;
            tmpArr[ptr] = arr[r1][c1];
            ptr++; ptr1++;
        }
        
        while(ptr2 < size2) {
            int r2 = mid + 1 + ptr2/k;
            int c2 = ptr2 % k;
            tmpArr[ptr] = arr[r2][c2];
            ptr++; ptr2++;
        }
        
        // copy from tmpArr to arr
        for(int i=0;i<size1 + size2;i++) {
            int row = i / k;
            int col = i % k;
            
            arr[l + row][col] = tmpArr[i];
        }
    }
    
    public static ArrayList<Integer> heapApproach(int [][] arr, int k) {
        Comparator<int []> compr = (arr1, arr2) -> arr1[0] - arr2[0];
        PriorityQueue<int [] > pq = new PriorityQueue<>(compr);
        
        for(int i=0;i<k;i++) {
            pq.add(new int[] {arr[i][0], i, 0});
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        
        while(!pq.isEmpty()) {
            var tmp = pq.poll();
            
            if(tmp[2] < k-1) {
                int i = tmp[1];
                int j = tmp[2];
                
                pq.add(new int[] {arr[i][j+1], i, j+1});
            }
            res.add(tmp[0]);
        }
        
        return res;
    }
    
    public static ArrayList<Integer> mergeKArrays(int[][] arr, int k) {
        // Write your code here.
        /*
        
            divideAndConquer(arr, 0, k-1, k);
            ArrayList<Integer> list = new ArrayList<>();
            for(int i=0;i<k;i++) {
                for(int j=0;j<k;j++) list.add(arr[i][j]);
            }
            return list;
        */

        return heapApproach(arr, k);
    }
}
```