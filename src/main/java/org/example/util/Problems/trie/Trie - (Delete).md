Problem: [Trie | (Delete)](https://www.geeksforgeeks.org/problems/trie-delete/1)

```java
/*Complete the function below
Node is as follows:
class TrieNode 
{
    char content; 
    boolean isEnd; 
    int count;  
    LinkedList<TrieNode> childList; 
    public TrieNode(char c)
    {
        childList = new LinkedList<TrieNode>();
        isEnd = false;
        content = c;
        count = 0;
    }  
    public TrieNode subNode(char c)
    {
        if (childList != null)
            for (TrieNode eachChild : childList)
                if (eachChild.content == c)
                    return eachChild;
        return null;
    }
}*/
class Solution
{
    
    public static void printingTrie(TrieNode root, String soFar) {
        if(root.isEnd) {
            System.out.println(soFar + root.content + " x " + root.count);
        }
        
        for(var child: root.childList) {
            if(child != null) {
                printingTrie(child, soFar + root.content);
            }
        }
    }
    
    public static void traverse(TrieNode root1, char [] key, int idx) {
        if(idx == key.length) { // last
            root1.isEnd = false;
            return;
        }
        
        for(var child: root1.childList) {
            if(child.content - key[idx] == 0) {
                traverse(child, key, idx + 1);
            }
        }

    }
    
    public static void deleteKey(TrieNode root,char[] key)
    {
     //add code here.
        // printintTrie(root, "");
        traverse(root, key, 0);
     }
}
```