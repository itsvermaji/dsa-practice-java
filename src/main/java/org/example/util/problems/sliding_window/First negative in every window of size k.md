Problem: [First negative in every window of size k](https://www.geeksforgeeks.org/problems/first-negative-integer-in-every-window-of-size-k3345/1)

```java
class Solution {

    // Function to find the first negative integer in every window of size k
    static List<Integer> FirstNegativeInteger(int arr[], int k) {
        // write code here
        Queue<Integer> que = new LinkedList<>();
        
        int i = 0;
        while(i < k) {
            if(arr[i] < 0) que.add(arr[i]);
            i++;
        }
        
        List<Integer> list = new ArrayList<>();
        int val = que.isEmpty() ? 0 : que.peek();
        list.add(val);
        
        while(i < arr.length) {
            // add
            if(arr[i] < 0)
                que.add(arr[i]);
            
            // pop
            if(!que.isEmpty() && que.peek() == arr[i - k])
                que.poll();
            
            // get value
            val = que.isEmpty() ? 0 : que.peek();
            list.add(val);
            
            i++;
        }
        
        return list;
    }
}
```