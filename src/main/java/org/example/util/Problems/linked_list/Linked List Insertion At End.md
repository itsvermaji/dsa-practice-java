Problem: [Linked List Insertion At End](https://www.geeksforgeeks.org/problems/linked-list-insertion-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Node{


    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}

class Solution {
    // Function to insert a node at the end of the linked list.
    Node insertAtEnd(Node head, int x) {
        if(head == null) {
            return new Node(x);
        }
        // code here
        Node pre = null, curr = head;
        
        while(curr != null) {
            pre = curr;
            curr = curr.next;
        }
        
        pre.next = new Node(x);
        
        return head;
    }
}