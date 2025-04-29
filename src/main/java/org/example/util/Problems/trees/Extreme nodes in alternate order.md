Problem: [Extreme nodes in alternate order](https://www.geeksforgeeks.org/problems/extreme-nodes-in-alternate-order/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    public ArrayList<Integer> getExtremeNodes(Node root) {
        var result = new ArrayList<Integer>();
        Queue<Node> que = new LinkedList<>();
        que.add(root);
        que.add(null);
        
        boolean isFirst = false;
        Node node = null;
        while(!que.isEmpty()) {
            Node tmp = que.poll();
            
            if(tmp == null) {
                result.add(node.data);
                
                if(que.isEmpty()) return result;
                
                node = null;
                isFirst = !isFirst;
                que.add(null);
                continue;
            }
            
            if(isFirst && node == null) {
                node = tmp;
            }
            
            if(!isFirst) {
                node = tmp;
            }
            
            // System.out.print(tmp.data + " ");
            if(tmp.left != null) que.add(tmp.left);
            if(tmp.right != null) que.add(tmp.right);
        }
        
        return result;
    }
    
    public ArrayList<Integer> extremeNodes(Node root) {
        // add code here.
        
        return getExtremeNodes(root);
    }
}
```