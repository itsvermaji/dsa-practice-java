Problem: [Delete all occurrences of a given key in a doubly linked list](https://www.geeksforgeeks.org/problems/delete-all-occurrences-of-a-given-key-in-a-doubly-linked-list/1)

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
static Node deleteAllOccurOfX(Node head, int x) {
// Write your code here

        Node newNode = new Node();
        newNode.data = -1;
        newNode.next = head;
        head.prev = newNode;
        
        Node curr = newNode;
        
        while(curr != null) {
            if(curr.data == x) {
                // delete this node
                Node preNode = curr.prev;
                preNode.next = curr.next;
                
                if(curr.next != null) {
                    curr.next.prev = preNode;
                }
                
                curr.prev = null;
                curr.next = null;
                curr = preNode;
            }
            
            curr = curr.next;
        }
        
        return newNode.next;
    }
}