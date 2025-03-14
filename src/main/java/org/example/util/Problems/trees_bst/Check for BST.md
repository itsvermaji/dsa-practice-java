Problem: [Check for BST](https://www.geeksforgeeks.org/problems/check-for-bst/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
// Function to check whether a Binary Tree is BST or not.

    private int inf = (int) 1e6;
    
    boolean isLeafNode(Node root) {
        return root.left == null && root.right == null;
    }
    
    Pair bstUtil(Node root, boolean [] ans) {   // pair will be having min, max from each node.
        if(isLeafNode(root)) {
            return new Pair(root.data, root.data);
        }
        
        var list = new ArrayList<Integer>();
        list.add(root.data);

        if(root.left != null) { // root must be greater than the min max values of left subtree
            var pr = bstUtil(root.left, ans);   
            ans[0] &= (root.data > pr.first && root.data > pr.second);
            
            list.add(pr.first);
            list.add(pr.second);
        }
        
        if(root.right != null) {
            var pr = bstUtil(root.right, ans);
            ans[0] &= (root.data < pr.first && root.data < pr.second);
            list.add(pr.first);
            list.add(pr.second);
        }
        
        Collections.sort(list);
        
        return new Pair(list.get(0), list.get(list.size() - 1));
    }
    
    boolean isBST(Node root) {
        // code here.
        boolean [] ans = new boolean[1];
        ans[0] = true;
        bstUtil(root, ans);
        return ans[0];
    }
}
```
Hello there