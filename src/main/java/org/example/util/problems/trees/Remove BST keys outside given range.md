Problem: [Remove BST keys outside given range](https://www.geeksforgeeks.org/problems/remove-bst-keys-outside-given-range/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    Node recApproach(Node root, int l, int r) {
        if(root == null) return null;
        
        Node node = root;
        if(node.data < l) {
            node = recApproach(root.right, l, r);
        } else if(node.data > r) {
            node = recApproach(root.left, l, r);
        } else {
            node.left = recApproach(root.left, l, r);
            node.right = recApproach(root.right, l, r);
        }
        
        return node;
    }
    
    Node removekeys(Node root, int l, int r) {
        // code here
        
        return recApproach(root, l, r);
    }
}
```