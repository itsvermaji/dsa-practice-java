Problem: [Odd even level difference](https://www.geeksforgeeks.org/problems/odd-even-level-difference/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/*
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
class Solution
{
    
    private int oddSum = 0;
    private int evenSum = 0;
    
    
    void recursiveApproach(Node root, boolean isOdd) {
        if(root == null) return;
        
        if(isOdd) {
            oddSum += root.data;
        } else {
            evenSum += root.data;
        }
        
        recursiveApproach(root.left, !isOdd);
        recursiveApproach(root.right, !isOdd);
    }
    
	int getLevelDiff(Node root)
	{
	    //code here
	    recursiveApproach(root, true);
	    return oddSum - evenSum;
	}
}
```