Problem: [Bottom View of Binary Tree](https://www.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1)

```java
class Solution {
    // Function to return a list containing the bottom view of the given tree.
    
    public void recApproach(Map<Integer, int []> map, Node root, int horizontal, int level) {
        if(root == null) return;
        
        int [] tmp = map.getOrDefault(horizontal, null);
        if(tmp == null || level > tmp[1]) {
            map.put(horizontal, new int[] {root.data, level});
        }
        
        recApproach(map, root.right, horizontal + 1, level + 1);
        recApproach(map, root.left, horizontal - 1, level + 1);
    }
    
    public ArrayList<Integer> bottomView(Node root) {
        // Code here
        Map<Integer, int []> map = new TreeMap<>();
        
        recApproach(map, root, 0, 0);
        
        ArrayList<Integer> lis = new ArrayList<>();
        for(var key: map.keySet()) {
            lis.add(map.get(key)[0]);
        }
        
        return lis;
    }
}
```