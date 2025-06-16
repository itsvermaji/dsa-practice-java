Problem: [Top View of Binary Tree](https://www.geeksforgeeks.org/problems/top-view-of-binary-tree/1)

```java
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

class Pair {
    Node first;
    int hd;
    
    public Pair(Node n, int d) {
        first = n;
        hd = d;
    }
}

class Solution {
    // Function to return a list of nodes visible from the top view
    // from left to right in Binary Tree.
    
    static ArrayList<Integer> levelOrder(Node node) {
        ArrayList<Integer> result = new ArrayList<>();
        if(node == null) return result;
        
        Map<Integer, Integer> map = new TreeMap<>();
        
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(node, 0));
        queue.add(null);
        
        while(!queue.isEmpty()) {
            while(queue.peek() != null) {
                Pair pr = queue.poll();
                
                if(!map.containsKey(pr.hd)) {
                    map.put(pr.hd, pr.first.data);
                }
                
                if(pr.first.left != null) {
                    queue.add(new Pair(pr.first.left, pr.hd - 1));
                }
                if(pr.first.right != null) {
                    queue.add(new Pair(pr.first.right, pr.hd + 1));
                }
            }
            
            queue.poll();
            
            if(!queue.isEmpty())
                queue.add(null);
        }
    
        for(var k: map.values()) {
            result.add(k);
        }        

        return result;
    }
    
    static ArrayList<Integer> topView(Node root) {
        // code here
        return levelOrder(root);
    }
}
```