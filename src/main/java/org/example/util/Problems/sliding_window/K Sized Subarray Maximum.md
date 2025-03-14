Problem: [K Sized Subarray Maximum](https://www.geeksforgeeks.org/problems/maximum-of-all-subarrays-of-size-k3101/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    public ArrayList<Integer> maxOfSubarrays(int arr[], int k) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        Deque<Integer> deque = new LinkedList<>();
        int max = -1;
        for(int i=0;i<k;i++) {
            int ele = arr[i];
            while(!deque.isEmpty() && deque.peekFirst() < ele) {
                deque.pollFirst();
            }
            deque.addFirst(ele);
        }
        
        max = deque.peekLast();
        list.add(max);
        
        for(int i=k;i<arr.length; i++) {
            int ele = arr[i];
            
            while(!deque.isEmpty() && deque.peekFirst() < ele) {
                deque.pollFirst();  // add new element
            }
            deque.addFirst(ele);
            
            // remove from front till ele <= que element
            // add to the deque
            int rmNum = arr[i - k];
            if(!deque.isEmpty() && deque.peekLast() == rmNum) {
                deque.pollLast();   // then remove from back.
            }
            
            // then max = Math.max(deque, currInt);
            max = deque.peekLast();
            list.add(max);
        }
        
        return list;
    }
}
```