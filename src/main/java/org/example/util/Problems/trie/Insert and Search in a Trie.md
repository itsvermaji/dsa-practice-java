Problem: [Insert and Search in a Trie](https://www.geeksforgeeks.org/problems/trie-insert-and-search0651/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
/*
static final int ALPHABET_SIZE = 26;

    // trie node
    static class TrieNode {
        TrieNode[] children = new TrieNode[ALPHABET_SIZE];

        // isEndOfWord is true if the node represents
        // end of a word
        boolean isEndOfWord;

        TrieNode() {
            isEndOfWord = false;
            for (int i = 0; i < ALPHABET_SIZE; i++) children[i] = null;
        }
    };
*/
//Function to insert string into TRIE.
static void insert(TrieNode root, String key) 
    {
        // Your code here
        TrieNode curr = root;
        for(int i=0;i<key.length();i++) {
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null)
                curr.children[idx] = new TrieNode();
            curr = curr.children[idx];
            if(i == key.length() - 1) {
                curr.isEndOfWord = true;
            }
        }

    }
//Function to use TRIE data structure and search the given string.
static boolean search(TrieNode root, String key)
    {
        // Your code here
        TrieNode curr = root;
        for(int i=0;i<key.length();i++) {
            int idx = key.charAt(i) - 'a';
            curr = curr.children[idx];

            if(curr == null) break;

            if(i == key.length() - 1 && curr.isEndOfWord) {
                return curr.isEndOfWord;
            }
        }

        return false;
    }