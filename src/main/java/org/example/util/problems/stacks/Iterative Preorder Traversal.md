Problem: [Iterative Preorder Traversal](https://www.geeksforgeeks.org/iterative-preorder-traversal/)

```java
/*
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/


//Back-end complete function Template for Java
class Solution {
    
    static ArrayList<Integer> iterative(Node node) {
        ArrayList<Integer> list = new ArrayList<>();
        Stack<Node> stk = new Stack<>();
        stk.push(node);
        
        while(!stk.isEmpty()) {
            var tmp = stk.pop();
            list.add(tmp.data);
            if(tmp.right != null)
                stk.push(tmp.right);
            if(tmp.left != null)
                stk.push(tmp.left);
        }
        
        return list;
    }
    
    // Function to return a list containing the preorder traversal of the tree.
    static ArrayList<Integer> preorder(Node root) {
        // write code here
        return iterative(root);
    }
}
```