Problem: [Smaller on Left](https://www.geeksforgeeks.org/problems/smallest-number-on-left3403/0)

```java
class Solution{
    static List<Integer> leftSmaller(int n, int a[])
    {
        //code here
        List<Integer> ans = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        for(int i=0;i<n;i++) {
            if(i == 0) ans.add(-1);
            else {
                while(!stk.isEmpty() && a[i] <= stk.peek()) {
                    stk.pop();
                }
                
                int val = stk.isEmpty() ? -1 : stk.peek();
                ans.add(val);
            }
            stk.add(a[i]);
        }
        
        return ans;
    }
}
```