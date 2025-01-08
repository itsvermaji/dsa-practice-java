Problem: [Doubly linked list Insertion at given position](https://www.geeksforgeeks.org/problems/insert-a-node-in-doubly-linked-list/1)

```java
/* Structure of Doubly Linked List
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data = data;
        next = prev = null;
    }
}*/

class Solution {
    // Function to insert a new node at given position in doubly linked list.
    Node addNode(Node head, int p, int x) {
        // Your code here
        Node newNode = new Node(x);
        p++;    // 1 based indexing
        
        Node curr = head, prev = null;
        while(p-- != 0) {
            prev = curr;
            curr = curr.next;
        }
        
        prev.next = newNode;
        newNode.prev = prev;
        
        if(curr != null) {
            curr.prev = newNode;
            newNode.next = curr;
        }
     
        return head;   
    }
}