Problem: [Doubly Linked List Traversal](https://www.geeksforgeeks.org/problems/display-doubly-linked-list--154650/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Node
{
    int data;
    Node next, prev;
    Node(int data)
    {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
*/

public static ArrayList<Integer> displayList(Node head)
{
    // your code here
    Node curr = head, prev = null;
    ArrayList<Integer> list = new ArrayList<>();
    
    while(curr != null) {
        prev = curr;
        curr = curr.next;
        list.add(prev.data);
    }
    
    return list;
}