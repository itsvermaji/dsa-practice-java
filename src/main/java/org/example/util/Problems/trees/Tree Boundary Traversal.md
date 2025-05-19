Problem: [Tree Boundary Traversal](https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1)

```java
/*
class Node
{
    int data;
    Node left, right;

    public Node(int d)
    {
        data = d;
        left = right = null;
    }
}
*/

class Solution {
    
    boolean isLeaf(Node node) {
        return node.left == null && node.right == null;
    }
    
    void getLeft(Node node, List<Integer> tmp) {
        if(node == null || isLeaf(node)) return;
        
        tmp.add(node.data);
        
        getLeft(node.left, tmp);
        
        if(node.left == null)
            getLeft(node.right, tmp);
    }
    
    void getRight(Node node, List<Integer> tmp) {
        if(node == null || isLeaf(node)) return;
        
        
        getRight(node.right, tmp);
        
        if(node.right == null)
            getRight(node.left, tmp);
            
        tmp.add(node.data);
    }
    
    void getLeafNodes(Node node, List<Integer> tmp) {
        if(isLeaf(node)) {
            tmp.add(node.data);
        }
        
        if(node.left != null)
            getLeafNodes(node.left, tmp);
        
        if(node.right != null)
            getLeafNodes(node.right, tmp);
    }
    
    ArrayList<Integer> boundaryTraversal(Node node) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>(List.of(node.data));
        
        // System.out.println(node.data);
        getLeft(node.left, ans);
        // System.out.println(tmp);
        
        if(!isLeaf(node))
            getLeafNodes(node, ans);
        
        getRight(node.right, ans);

        return ans;
    }
}

```