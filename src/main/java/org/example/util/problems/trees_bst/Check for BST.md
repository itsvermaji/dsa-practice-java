Problem: [Check for BST](https://www.geeksforgeeks.org/problems/check-for-bst/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

### Reference Solutions
>* [Check if a Binary Tree is BST or not](https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/)


```java
    /*  Reference   */
class Solution {
    int max = Integer.MIN_VALUE;  // Use a class-level variable to retain value across recursive calls

    boolean isBST(Node root) {
        if (root == null) return true;

        if (!isBST(root.left)) return false;

        if (root.data <= max) return false;  // Ensure strictly increasing order

        max = root.data;  // Update max to the current node value

        return isBST(root.right);
    }
}

```


```java
    /*      Approach 2      */

class Solution {
    // Function to check whether a Binary Tree is BST or not.
    boolean bstUtil(Node root, Integer [] preNode) {
        if(root == null) return true;

        boolean ans = true;

        ans &= bstUtil(root.left, preNode);

        if(preNode[0] != null) {
            ans &= root.data > preNode[0];
        }
        preNode[0] = root.data;

        ans &= bstUtil(root.right, preNode);
        return ans;
    }

    boolean isBST(Node root) {
        // code here.
        Integer [] preNode = {null};
        return bstUtil(root, preNode);
    }
}
```

```java
/*      Approach 1      */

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

