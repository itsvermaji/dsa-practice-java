Problem: [Height of Binary Tree](https://www.geeksforgeeks.org/problems/height-of-binary-tree/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    // Function to find the height of a binary tree.
    
    int recApproach(Node node) {
        if(node == null) return 0;
        return 1 + Math.max(recApproach(node.left), recApproach(node.right));
    }
    
    int height(Node node) {
        // code here
        return recApproach(node) - 1;
    }
}
```