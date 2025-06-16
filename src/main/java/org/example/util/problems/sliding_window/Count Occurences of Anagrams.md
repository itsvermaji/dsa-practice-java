Problem: [Count Occurences of Anagrams](https://www.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1)

```java
class Solution {
    
        boolean compareMaps(Map<Character, Integer> map1, Map<Character, Integer> map2) {
        if(map1.size() != map2.size()) return false;

        for(var key: map1.keySet()) {
            if(!map2.containsKey(key) || (map1.get(key) != map2.get(key))) {
                return false;
            }
        }

        return true;
    }

    int search(String pat, String txt) {
        // code here
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for(int i=0;i<pat.length();i++) {
            char c = pat.charAt(i);
            char d = txt.charAt(i);
            map1.computeIfPresent(c, (key, val) -> val + 1);
            map1.computeIfAbsent(c, (key) -> 1);

            map2.computeIfPresent(d, (key, val) -> val + 1);
            map2.computeIfAbsent(d, (key) -> 1);
        }

        int cnt = compareMaps(map1, map2) ? 1 : 0;
        int winLength = pat.length();
        for(int i=pat.length(); i < txt.length();i++) {
            char c = txt.charAt(i); // add character
            map2.computeIfPresent(c, (key, val) -> val + 1);
            map2.computeIfAbsent(c, (key) -> 1);

            c = txt.charAt(i - winLength);  // delete character
            if(map2.get(c) == 1) {
                map2.remove(c);
            } else{
                map2.computeIfPresent(c, (key, val) -> val - 1);
            }

            // first compare
            boolean isSame = compareMaps(map1, map2);
            if(isSame) cnt++;
        }

        return cnt;
    }
}
```