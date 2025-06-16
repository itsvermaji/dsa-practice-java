Problem: [Count distinct elements in every window](https://www.geeksforgeeks.org/problems/count-distinct-elements-in-every-window/1)

```java
class Solution {
    ArrayList<Integer> countDistinct(int arr[], int k) {
        // code here
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<k;i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        res.add(map.size());
        
        for(int i=k;i<arr.length;i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            map.put(arr[i - k], map.get(arr[i - k]) - 1);
            if(map.get(arr[i - k]) == 0) {
                map.remove(arr[i - k]);
            }
            
            res.add(map.size());
        }
        
        return res;
    }
}
```