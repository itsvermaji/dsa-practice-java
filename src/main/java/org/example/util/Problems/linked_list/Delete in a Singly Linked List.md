Problem: [Delete in a Singly Linked List](https://www.geeksforgeeks.org/problems/delete-a-node-in-single-linked-list/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/* Linklist node structure
class Node
{
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/
class Solution {
    Node deleteNode(Node head, int x) {
        // code here
        if(x == 1)
            return head.next;
        
        // take care of 1st and last
        Node curr = head, pre = null;
        int idx = 1;
        
        while(idx != x) {
            pre = curr;
            curr = curr.next;
            idx++;
        }
        
        pre.next = curr.next;
        return head;
    }
}