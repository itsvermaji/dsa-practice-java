Problem: [Ancestors in Binary Tree](https://www.geeksforgeeks.org/problems/ancestors-in-binary-tree/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/*class Node of the binary tree
class Node
{
    int data;
    Node left, right;
    Node(int key)
    {
        data = key;
        left = right = null;
    }
}*/
class Solution {
    
    public boolean recApproach(Node root, ArrayList<Integer> stk, int target) {
        if(root == null) return false;
        if(root.data == target) {
            // System.out.println(stk);
            return true;
        }
        
        stk.add(root.data);
        boolean targetFound = recApproach(root.left, stk, target);
        
        if(!targetFound) {
            targetFound |= recApproach(root.right, stk, target);
        }
        
        if(!targetFound) {
            stk.remove(stk.size() - 1);
        }
        
        return targetFound;
    }

    public ArrayList<Integer> Ancestors(Node root, int target) {
        // add your code here
        ArrayList<Integer> result = new ArrayList<>();
        recApproach(root, result, target);
        
        Collections.reverse(result);
        
        return result;
    }
}
```