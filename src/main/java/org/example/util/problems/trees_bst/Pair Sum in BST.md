Problem: [Pair Sum in BST](https://www.geeksforgeeks.org/problems/find-a-pair-with-given-target-in-bst/1)

```java
/*
class Node {
    int data;
    Node left, right;

    public Node(int d) {
        data = d;
        left = right = null;
    }
}
*/
class Solution {
    
    void prepareHash(Node root, Map<Integer, Integer> map) {
        if(root == null) return;
        
        map.put(root.data, map.getOrDefault(root.data, 0) + 1);
        
        prepareHash(root.left, map);
        prepareHash(root.right, map);
    }
    
    boolean find(Node root, Map<Integer, Integer> map, int target) {
        if(root == null) return false;
        
        if(target == 2 * root.data && map.get(root.data) > 1) {
            return true;
        } else if(target != 2 * root.data && map.containsKey(target - root.data)) {
            return true;
        }
        
        return find(root.left, map, target) || find(root.right, map, target);
    }
    
    boolean findTarget(Node root, int target) {
        // Write your code here
        Map<Integer, Integer> map = new HashMap<>();
        prepareHash(root, map);
        
        // System.out.println(map);
        return find(root, map, target);
    }
}
```