Problem: [Maximum sum leaf to root path](https://www.geeksforgeeks.org/problems/maximum-sum-leaf-to-root-path/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/*
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}
*/

//User function Template for Java

class Solution
{
    private static int inf = - (int) 1e7;
    
    public static int recursiveApproach(Node root) {
        if(root == null) return 0;
        
        int left = inf;
        int right = inf;
        
        if(root.left != null) left = recursiveApproach(root.left);
        if(root.right != null) right = recursiveApproach(root.right);
        
        return root.data + ( (left == right && left == inf) ? 0 : Math.max(left, right));
    }
    
    public static int maxPathSum(Node root)
    {
        //code here
        
        return recursiveApproach(root);
    }
}
```