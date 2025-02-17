Problem: [Find pairs with given sum in doubly linked list](https://www.geeksforgeeks.org/problems/find-pairs-with-given-sum-in-doubly-linked-list/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
// Definition for singly Link List Node
class Node
{
int data;
Node next,prev;

    Node(int x){
        data = x;
        next = null;
        prev = null;
    }
}

You can also use the following for printing the link list.
Node.printList(Node node);
*/

class Solution {
public static ArrayList<ArrayList<Integer>> findPairsWithGivenSum(int target, Node head) {
// code here
Node frontPtr = head, lastPtr = head;

        while(frontPtr.next != null) {
            frontPtr = frontPtr.next;
            lastPtr = frontPtr;
        }
        
        // using two pointers algo
        ArrayList<ArrayList<Integer>> pairs = new ArrayList<>();
        frontPtr = head;
        while(frontPtr != lastPtr) {
            int sum = frontPtr.data + lastPtr.data;
            if(sum == target) {
                pairs.add(new ArrayList<>(List.of(frontPtr.data, lastPtr.data)));
                frontPtr = frontPtr.next;
            } else if(sum < target) {
                frontPtr = frontPtr.next;
            } else {
                lastPtr = lastPtr.prev;
            }
        }
        
        return pairs;
    }
}