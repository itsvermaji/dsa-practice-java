Problem: [Find the first node of loop in linked list](https://www.geeksforgeeks.org/problems/find-the-first-node-of-loop-in-linked-list--170645/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
// User function Template for Java

/* class Node
{
    int data;
    Node next;

    Node(int x)
    {
        data = x;
        next = null;
    }
}*/

class Solution {
    // Function to find first node if the linked list has a loop.
    
    public static Node loopNode(Node head) {
        Node fastPtr = head.next, slowPtr = head;
        
        boolean alternate = false;
        
        while(fastPtr != null && fastPtr != slowPtr) {
            fastPtr = fastPtr.next;
            
            if(alternate) {
                slowPtr = slowPtr.next;
            }
            
            alternate = !alternate;
        }
        
        
        return fastPtr;
    }
    
    
    
    public static Node findFirstNode(Node head) {
        // code here
        Node node = loopNode(head);
        
        if(node == null)
            return null;
        
        Set<Node> cycleNodes = new HashSet<>();
        
        Node curr = node;
        do {
            cycleNodes.add(curr);
            curr = curr.next;
        } while(curr != node);
        
        
        curr = head;
        while(!cycleNodes.contains(curr)) {
            curr = curr.next;
        }
        
        return curr;
    }
}