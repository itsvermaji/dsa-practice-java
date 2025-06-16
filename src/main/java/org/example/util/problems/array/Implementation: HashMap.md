Problem: [Implementation: HashMap](https://www.naukri.com/code360/problems/implementation-hashmap_630343?topList=top-uber-coding-interview-questions&problemListRedirection=true&leftPanelTabValue=PROBLEM)

```java
import java.util.*;

class Node {
    String key;
    int value;
    Node left;

    public Node(String key, int val) {
        this.key = key;
        value = val;
        left = null;
    }

    public static Node to(String key, int val) {
        return new Node(key, val);
    }
}

public class myHashMap 
{

    int hashBucketSize = (int) 1e5;
    int mapSize = 0;
    Node [] hashArr;

    public myHashMap() 
    {
        // Implement the Constructor(s).
        hashArr = new Node[hashBucketSize];
    }

    public int getHash(String key) {
        return (Objects.hash(key) % hashBucketSize + hashBucketSize) % hashBucketSize;
    }

    public void insert(String key, int value) 
    {
        // Implement the insert(k, v) function.
        int hashVal = getHash(key);
        
        if(hashArr[hashVal] == null) {
            hashArr[hashVal] = Node.to(key, value);
            mapSize++;
        } else {
            boolean exists = false;
            Node curr = hashArr[hashVal], pre = null;
            while(curr != null) {
                if(curr.key.equals(key)) {
                    curr.value = value;
                    exists = true;
                    break;
                }

                pre = curr;
                curr = curr.left;
            }

            if(!exists) {
                pre.left = Node.to(key, value);
                mapSize++;
            }
        }
    }

    public int get(String key) 
    {
        // Implement the get(k) function.
        int bucket = getHash(key);
        Node curr = hashArr[bucket];
        if(curr == null) return -1;

        Node pre = null;
        while(curr != null) {
            if(curr.key.equals(key)) {
                return curr.value;
            }

            curr = curr.left;
        }

        return -1;
    }

    public void remove(String key) 
    {
        // Implement the remove(k) function.
        int bucket = getHash(key);
        if(hashArr[bucket] == null) return;

        Node curr = hashArr[bucket], pre = hashArr[bucket];
        while(curr != null) {
            if(curr.key.equals(key)) {
                break;
            }
            pre = curr;
            curr = curr.left;
        }

        if(curr == null) return;

        if(curr == hashArr[bucket]) {   // head is removed
            hashArr[bucket] = curr.left;
        } else {
            pre.left = curr.left;
            curr.left = null;
        }

        mapSize--;
    }

    public boolean search(String key) 
    {
        // Implement the search(k) function. 
        int bucket = getHash(key);
        Node curr = hashArr[bucket];
        if(curr == null) return false;

        Node pre = null;
        while(curr != null) {
            if(curr.key.equals(key)) {
                return true;
            }

            curr = curr.left;
        }

        return false;
    }

    public int getSize() 
    {
        // Implement the getSize() function.
        return mapSize;
    }

    public boolean isEmpty() 
    {
        // Implement the isEmpty() function.
        return mapSize == 0;
    }

}
```