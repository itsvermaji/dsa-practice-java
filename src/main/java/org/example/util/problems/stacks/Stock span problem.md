Problem: [Stock span problem](https://www.geeksforgeeks.org/problems/stock-span-problem-1587115621/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        // write code here
        int n = arr.length;
        ArrayList<Integer> count = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        
        Stack<Integer> stk = new Stack<>();
        for(int i=0;i<n;i++) {
            int cnt = 1;
            while(!stk.isEmpty() && arr[i] >= arr[stk.peek()]) {
                cnt += count.get(stk.pop());
            }
            
            count.add(cnt);
            stk.push(i);
        }
        
        return count;
    }
}
```