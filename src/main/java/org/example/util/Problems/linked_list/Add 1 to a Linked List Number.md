Problem: [Add 1 to a Linked List Number](https://www.geeksforgeeks.org/problems/add-1-to-a-number-represented-as-linked-list/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/

class Solution {
    
    public Node reverseList(Node head) {
        if(head.next == null)
            return head;
            
        Node curr = head, next = head.next;
        curr.next = null;
        Node tail = next.next;
        
        while(next != null) {
            next.next = curr;
            
            curr = next;
            next = tail;
            
            if(tail != null)
                tail = tail.next;
        }
    
        return curr;
    }
    
    
    public Node addOne(Node head) {
        // code here.
        head = reverseList(head);
            
        int carry = 1;
        Node curr = head, prev = null;
        while(curr != null) {
            // do operation on curr
            int val = curr.data + carry;
            curr.data = val % 10;
            carry = val / 10;
            
            prev = curr;
            curr = curr.next;
        }
        
        if(carry > 0) {
            prev.next = new Node(carry);
        }
        
        return reverseList(head);
    }
}