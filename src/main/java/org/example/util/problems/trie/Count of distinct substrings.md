Problem: [Count of distinct substringsA](https://www.geeksforgeeks.org/problems/count-of-distinct-substrings/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Node {
    boolean isEndWord = false;
    Node [] children = new Node[26];
    
    public Node() {
        for(int i=0;i<26;i++) {
            children[i] = null;
        }
    }
}


class GfG
{
    
    public static int countEndWords(Node root) {
        
        int count = root.isEndWord == true ? 1 : 0;
        for(int i=0;i<26;i++) {
            if(root.children[i] != null) {
                count += countEndWords(root.children[i]);
            }
        }
        
        return count;
    }
   public static int countDistinctSubstring(String st)
   {
       //your code here
       Node root = new Node();
       
       for(int i=0;i<st.length();i++) {
           Node curr = root;
           for(int j=i;j<st.length();j++) {
               char letter = st.charAt(j);
               int idx = letter - 'a';
               
               if(curr.children[idx] == null)
                    curr.children[idx] = new Node();
                
                curr = curr.children[idx];
                curr.isEndWord = true;
           }
       }
       
       
       // find all the isEndWord counts
        return countEndWords(root) + 1; // +1 for empty string
   }
}