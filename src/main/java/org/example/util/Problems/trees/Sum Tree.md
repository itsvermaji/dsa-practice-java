Problem: [Sum Tree](https://www.geeksforgeeks.org/problems/sum-tree/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    boolean ans = true;
    
    boolean isLeafNode(Node node) {
        return node.left == null && node.right == null;
    }
    
    int recApproach(Node node) {
        if(node == null) return 0;
        if(isLeafNode(node)) 
            return node.data;
        
        int subTreeSum = recApproach(node.left) + recApproach(node.right);
        
        ans &= (node.data == subTreeSum);
        
        return node.data + subTreeSum;
    }
    
    
    boolean isSumTree(Node root) {
        // Your code here
        recApproach(root);
        return ans;
    }
}
```