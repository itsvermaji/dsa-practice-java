Problem: [Left View of Binary Tree](https://www.geeksforgeeks.org/problems/left-view-of-binary-tree/1)

```java
/* A Binary Tree node
class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}*/
class Solution {
    // Function to return list containing elements of left view of binary tree.
    
    
    public ArrayList<Integer> bfsSolution(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();

        if(root == null) return ans;
        
        Queue<Node> queue = new LinkedList<>();
        
        queue.add(root);
        queue.add(null);
        while(!queue.isEmpty()) {
            ans.add(queue.peek().data);
            while(queue.peek() != null) {
                Node tmp = queue.poll();
                
                if(tmp.left != null)
                    queue.add(tmp.left);
                if(tmp.right != null)
                    queue.add(tmp.right);
            }
            queue.poll();
            if(!queue.isEmpty())
                queue.add(null);
        }
        
        
        return ans;
    }
    
    ArrayList<Integer> leftView(Node root) {
        // code here
        
        return bfsSolution(root);
    }
}
```