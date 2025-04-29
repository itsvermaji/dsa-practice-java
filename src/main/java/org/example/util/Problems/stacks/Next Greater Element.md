Problem: [Next Greater Element](https://www.geeksforgeeks.org/problems/next-larger-element-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    // Function to find the next greater element for each element of the array.
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        for(int i=n-1;i>=0;i--) {
            if(i == n-1) list.add(-1);
            else {
                while(!stk.isEmpty() && arr[i] >= stk.peek()) {
                    stk.pop();
                }
                int nge = stk.isEmpty() ? -1 : stk.peek();
                list.add(nge);
            }
            
            stk.add(arr[i]);
        }

        Collections.reverse(list);
        return list;
    }
}
```
