

```java
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        
        while (current != null || !stack.isEmpty()) {
            // Go left as much as possible
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            
            // Now current is null, pop the last node
            current = stack.pop();
            result.add(current.val); // Visit the node
            
            // Go right after visiting
            current = current.right;
        }
        
        return result;
    }
}

```