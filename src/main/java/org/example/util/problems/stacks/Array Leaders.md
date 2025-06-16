Problem: [Array Leaders](https://www.geeksforgeeks.org/problems/leaders-in-an-array-1587115620/1#)

```java
class Solution {
    
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        
        // using next greater element approach
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        for(int i=arr.length - 1;i>=0;i--) {
            while(!stk.isEmpty() && arr[i] >= stk.peek()) {
                stk.pop();
            }
            
            if(stk.isEmpty())
                ans.add(arr[i]);
            
            stk.push(arr[i]);
        }
        
        Collections.reverse(ans);
        return ans;
    }
}

```