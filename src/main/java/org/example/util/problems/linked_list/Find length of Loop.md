Problem: [Find length of Loop](https://www.geeksforgeeks.org/problems/find-length-of-loop/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/*

class Node
{
    int data;
    Node next;
    Node(int d) {data = d; next = null; }
}

*/

// Function should return the length of the loop in LL.

class Solution {
    // Function to find the length of a loop in the linked list.
    
    public Node loopPresent(Node head) {
        Node fastPtr = head.next, slowPtr = head;
        
        boolean alternate = false;
        while(fastPtr != null && fastPtr != slowPtr) {
            fastPtr = fastPtr.next;
            
            if(alternate)
                slowPtr = slowPtr.next;
            
            alternate = !alternate;
        }
        
        return fastPtr;
    }
    
    
    public int countNodesinLoop(Node head) {
        // Add your code here.
        Node node = loopPresent(head);
        if(node == null)
            return 0;
        
        if(node.next == node)   // self loop
            return 1;

        int len = 1;
        Node curr = node;
        
        do {
            curr = curr.next;
            len++;
        }
        while(curr.next != node);
        
        return len;
    }
}