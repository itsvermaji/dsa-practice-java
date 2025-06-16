Problem: [Children Sum in a Binary Tree](https://www.geeksforgeeks.org/problems/children-sum-parent/1)

```java
/*Complete the function below
Node is as follows:
class Node{
    int data;
    Node left,right;

    Node(int key)
    {
        data = key;
        left = right = null;
    }
}

*/
class Solution {
    // Function to check whether all nodes of a tree have the value
    // equal to the sum of their child nodes.
    
    public static boolean isLeaf(Node root) {
        return root.left == null && root.right == null;
    }
    
    public static int sumUtil(Node node) {
        if(node == null) return 0;
        if(isLeaf(node)) return node.data;
        
        int left = sumUtil(node.left);
        int right = sumUtil(node.right);
        
        if(left == -1 || right == -1) return -1;
        
        int sum = left + right;
        
        return node.data == sum ? sum : -1;
    }
    
    public static int isSumProperty(Node root) {
        // add your code here
        return sumUtil(root) >= 0 ? 1 : 0;
    }
}
```